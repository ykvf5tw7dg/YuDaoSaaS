package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.codec;

import cn.hutool.core.util.HexUtil;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.IotFireTcpFrame;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums.IotFireHostTypeEnum;
import io.vertx.core.buffer.Buffer;
import lombok.extern.slf4j.Slf4j;

import java.util.function.Consumer;

/**
 * IoT 消防 TCP 帧编解码器
 * <p>
 * 基于消防协议 V1.0.7 的帧结构实现粘包/拆包处理，使用自建字节累加状态机解析（不复用 RecordParser）。
 * <p>
 * 帧结构：帧头(7A79,2B) [主机标识(1B,可选)] 设备动作(1B) body长度(2B大端) body(变长) 帧尾(6C,1B)
 * <p>
 * 主机标识存在性判定：帧头后第一字节 ∈ {0xFC,0xFD,0xFE,0xFF} 则为主机标识；否则视为设备动作（无主机标识）。
 *
 * @author eli
 */
@Slf4j
public class IotFireTcpFrameCodec {

    /**
     * 帧头第一字节
     */
    private static final byte FRAME_HEADER_0 = 0x7A;
    /**
     * 帧头第二字节
     */
    private static final byte FRAME_HEADER_1 = 0x79;
    /**
     * 帧尾字节
     */
    private static final byte FRAME_TAIL = 0x6C;

    /**
     * 内部累加缓冲
     */
    private byte[] accumBuffer = new byte[0];
    /**
     * 累加缓冲有效数据长度
     */
    private int accumSize = 0;

    /**
     * 解码：将新到的 Buffer 字节追加到内部累加缓冲，循环解析完整帧
     *
     * @param buffer        新到的数据
     * @param frameConsumer 完整帧回调
     */
    public void decode(Buffer buffer, Consumer<IotFireTcpFrame> frameConsumer) {
        // 追加新数据到累加缓冲
        byte[] incoming = buffer.getBytes();
        int newSize = accumSize + incoming.length;
        byte[] newBuffer = new byte[newSize];
        if (accumSize > 0) {
            System.arraycopy(accumBuffer, 0, newBuffer, 0, accumSize);
        }
        System.arraycopy(incoming, 0, newBuffer, accumSize, incoming.length);
        accumBuffer = newBuffer;
        accumSize = newSize;

        // 循环解析完整帧
        try {
            while (accumSize > 0) {
                int consumed = tryParse(accumBuffer, 0, accumSize, frameConsumer);
                if (consumed <= 0) {
                    // 没有可消费的字节（帧不完整或数据不足），等待后续数据
                    break;
                }
                // 移除已消费字节，保留未消费部分
                int remaining = accumSize - consumed;
                if (remaining > 0) {
                    System.arraycopy(accumBuffer, consumed, accumBuffer, 0, remaining);
                }
                accumSize = remaining;
            }
        } catch (Exception e) {
            log.warn("[decode][解析异常，丢弃当前不完整帧 {} 字节，等待后续数据重同步]", accumSize, e);
            // 丢弃当前不完整帧，等待后续数据重同步
            accumBuffer = new byte[0];
            accumSize = 0;
        }
    }

    /**
     * 尝试从数据中解析一帧
     *
     * @param data     数据数组
     * @param offset   起始偏移
     * @param length   可用长度
     * @param consumer 完整帧回调
     * @return 已消费的字节数（0 表示数据不足，需等待后续数据）
     */
    private int tryParse(byte[] data, int offset, int length, Consumer<IotFireTcpFrame> consumer) {
        int end = offset + length;
        int pos = offset;

        // 步骤 1：扫描定位帧头 0x7A 0x79
        int headerStart = -1;
        while (pos + 1 < end) {
            if (data[pos] == FRAME_HEADER_0 && data[pos + 1] == FRAME_HEADER_1) {
                headerStart = pos;
                break;
            }
            pos++;
        }
        // 没有找到完整帧头
        if (headerStart == -1) {
            // 如果最后一个字节是帧头首字节，保留它等待下次数据
            if (pos < end && data[pos] == FRAME_HEADER_0) {
                int discarded = pos - offset;
                if (discarded > 0) {
                    log.warn("[tryParse][丢弃无效字节 {} 字节]", discarded);
                }
                return discarded; // 保留 0x7A 字节
            }
            // 全部为无效字节，丢弃
            log.warn("[tryParse][丢弃无效字节 {} 字节]", length);
            return length;
        }
        // 丢弃帧头前的垃圾字节
        if (headerStart > offset) {
            log.warn("[tryParse][丢弃无效字节 {} 字节]", headerStart - offset);
        }
        pos = headerStart + 2; // 跳过帧头

        // 步骤 2：判定主机标识
        if (pos >= end) {
            // 仅剩帧头，数据不足，保留从帧头开始的数据
            return headerStart - offset;
        }
        byte b1 = data[pos];
        Byte hostId = null;
        if (b1 == (byte) 0xFC || b1 == (byte) 0xFD || b1 == (byte) 0xFE || b1 == (byte) 0xFF) {
            // 存在主机标识
            hostId = b1;
            pos++;
            // 需要至少读到动作字节
            if (pos >= end) {
                return headerStart - offset;
            }
        }
        byte action = data[pos];
        pos++; // 跳过动作字节

        // 步骤 3：读取 2 字节大端 body 长度（无符号 short）
        if (pos + 2 > end) {
            return headerStart - offset;
        }
        int bodyLen = ((data[pos] & 0xFF) << 8) | (data[pos + 1] & 0xFF);
        pos += 2;

        // 步骤 4：读取 body
        if (pos + bodyLen > end) {
            return headerStart - offset;
        }
        byte[] body = new byte[bodyLen];
        System.arraycopy(data, pos, body, 0, bodyLen);
        pos += bodyLen;

        // 步骤 5：读取帧尾并校验
        if (pos >= end) {
            return headerStart - offset;
        }
        byte tail = data[pos];
        if (tail != FRAME_TAIL) {
            // 帧尾校验失败，丢弃本帧（从帧头到此处），继续从后续字节重新扫描帧头
            log.warn("[tryParse][帧尾校验失败，期望 0x6C，实际 0x{}，丢弃本帧]",
                    HexUtil.encodeHexStr(new byte[]{tail}).toUpperCase());
            return pos + 1 - offset; // 消费到坏帧尾为止（含）
        }
        pos++; // 跳过帧尾

        // 步骤 6：组装帧并回调
        IotFireTcpFrame frame = IotFireTcpFrame.builder()
                .hostId(hostId)
                .hostType(IotFireHostTypeEnum.of(hostId))
                .action(action)
                .body(body)
                .build();
        consumer.accept(frame);

        // 步骤 7：返回已消费字节数
        return pos - offset;
    }

    /**
     * 编码：将 IotFireTcpFrame 编码为字节流
     * <p>
     * 字节序列：0x7A 0x79 +（若 hostId != null 写 1 字节 hostId）+ action + 2 字节大端 body 长度 + body + 0x6C
     *
     * @param frame 帧数据
     * @return 编码后的 Buffer
     */
    public Buffer encode(IotFireTcpFrame frame) {
        Buffer buffer = Buffer.buffer();
        // 写入帧头
        buffer.appendByte(FRAME_HEADER_0);
        buffer.appendByte(FRAME_HEADER_1);
        // 写入主机标识（如有）
        if (frame.getHostId() != null) {
            buffer.appendByte(frame.getHostId());
        }
        // 写入设备动作
        buffer.appendByte(frame.getAction());
        // 写入 body 长度（2 字节大端）
        byte[] body = frame.getBody();
        int bodyLen = (body == null) ? 0 : body.length;
        buffer.appendByte((byte) ((bodyLen >> 8) & 0xFF));
        buffer.appendByte((byte) (bodyLen & 0xFF));
        // 写入 body
        if (body != null && body.length > 0) {
            buffer.appendBytes(body);
        }
        // 写入帧尾
        buffer.appendByte(FRAME_TAIL);
        return buffer;
    }

}
