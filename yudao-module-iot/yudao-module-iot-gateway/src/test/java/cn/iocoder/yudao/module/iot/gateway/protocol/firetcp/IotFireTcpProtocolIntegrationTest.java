package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp;

import cn.hutool.core.util.HexUtil;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.codec.IotFireTcpFrameCodec;
import cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums.IotFireHostTypeEnum;
import io.vertx.core.Vertx;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.net.NetClient;
import io.vertx.core.net.NetClientOptions;
import io.vertx.core.net.NetSocket;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * IoT 消防边缘网关 TCP 协议集成测试（手动测试）
 *
 * <p>测试场景：消防边缘网关终端通过 TCP 协议连接平台，模拟认证、心跳、事件上报等流程
 *
 * <p>使用步骤：
 * <ol>
 *     <li>启动 yudao-module-iot-gateway 服务（fire_tcp 端口 8095）</li>
 *     <li>在 IoT 平台创建产品（协议类型：消防 TCP），记下 ProductKey</li>
 *     <li>在设备管理中添加设备，DeviceName 填写终端 MAC 地址（大写，无分隔符）</li>
 *     <li>修改本类中的常量：PRODUCT_KEY、DEVICE_MAC</li>
 *     <li>依次运行以下测试方法：
 *         <ul>
 *             <li>{@link #testAuth()} - 注册认证</li>
 *             <li>{@link #testHeartbeat()} - 心跳</li>
 *             <li>{@link #testFireAlarm()} - 火警上报</li>
 *             <li>{@link #testFault()} - 故障上报</li>
 *             <li>{@link #testFaultRecover()} - 故障恢复上报</li>
 *             <li>{@link #testFullFlow()} - 完整流程（认证→心跳→火警→故障→故障恢复）</li>
 *         </ul>
 *     </li>
 * </ol>
 *
 * <p>协议帧格式参考：消防边缘计算网关通信协议 V1.0.6
 *
 * @author eli
 */
@Slf4j
// @Disabled("手动集成测试，需要启动网关服务后运行")
public class IotFireTcpProtocolIntegrationTest {

    // ===================== 配置（根据实际情况修改） =====================

    private static final String SERVER_HOST = "127.0.0.1";
    private static final int SERVER_PORT = 8095;
    private static final int TIMEOUT_MS = 10000;

    /**
     * 产品 ProductKey（与 application.yaml 中 fire-tcp.product-key 一致）
     */
    private static final String PRODUCT_KEY = "RZqt43zQpGnnktrm";

    /**
     * 设备 MAC 地址（与设备管理中 DeviceName 一致，大写无分隔符）
     */
    private static final String DEVICE_MAC = "882E45D0CBE2";

    /**
     * 主机类型标识（0xFF=泰和安, 0xFE=海湾, 0xFD=海湾H, 0xFC=山鹰, null=其它/青鸟）
     * <p>
     * 根据实际终端选择，示例使用海湾(0xFE)
     */
    private static final Byte HOST_ID = (byte) 0xFE;

    /**
     * 终端版本号
     */
    private static final int DEVICE_VERSION = 2;

    // ===================== 帧头/帧尾常量 =====================

    private static final byte FRAME_HEADER_0 = 0x7A;
    private static final byte FRAME_HEADER_1 = 0x79;
    private static final byte FRAME_TAIL = 0x6C;

    // ===================== 设备动作常量 =====================

    private static final byte ACTION_AUTH = 0x01;
    private static final byte ACTION_EVENT = 0x02;
    private static final byte ACTION_DOWNSTREAM = 0x03;
    private static final byte ACTION_HEARTBEAT = 0x05;

    // ===================== 事件类型常量 =====================

    private static final short EVENT_ALARM = 0x0000;
    private static final short EVENT_FAULT_RECOVER = 0x0001;
    private static final short EVENT_FAULT = 0x0002;
    private static final short EVENT_MODULE_ON = 0x000A;
    private static final short EVENT_MODULE_OFF = 0x000B;

    // ===================== Vert.x 基础设施 =====================

    private static Vertx vertx;
    private static NetClient netClient;

    @BeforeAll
    static void setUp() {
        vertx = Vertx.vertx();
        NetClientOptions options = new NetClientOptions()
                .setConnectTimeout(TIMEOUT_MS)
                .setIdleTimeout(TIMEOUT_MS);
        netClient = vertx.createNetClient(options);
    }

    @AfterAll
    static void tearDown() {
        if (netClient != null) {
            netClient.close();
        }
        if (vertx != null) {
            vertx.close();
        }
    }

    // ===================== 认证测试 =====================

    /**
     * 注册认证测试
     * <p>
     * 发送认证帧：帧头 + 主机标识 + 0x01 + body长度 + MAC(6B) + 版本(1B) + 帧尾
     * 期望收到应答帧：帧头 + 主机标识 + 0x01 + body长度 + 时间戳(8B) + 主机号(1B) + 帧尾
     */
    @Test
    public void testAuth() throws Exception {
        log.info("========== 认证测试 ==========");

        // 1. 构建认证帧 body：MAC(6B) + 版本(1B)
        byte[] macBytes = HexUtil.decodeHex(DEVICE_MAC);
        byte[] authBody = new byte[7];
        System.arraycopy(macBytes, 0, authBody, 0, 6);
        authBody[6] = (byte) DEVICE_VERSION;

        // 2. 编码帧
        Buffer frame = buildFrame(HOST_ID, ACTION_AUTH, authBody);
        log.info("[testAuth][发送认证帧: {}]", frameToHex(frame));

        // 3. 连接并发送
        NetSocket socket = connect().get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
        try {
            CompletableFuture<Buffer> responseFuture = new CompletableFuture<>();
            socket.handler(responseFuture::complete);

            socket.write(frame);

            // 4. 接收应答
            Buffer response = responseFuture.get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
            log.info("[testAuth][收到应答帧: {}]", responseToHex(response));

            // 5. 解析应答 body：时间戳(8B) + 主机号(1B)
            byte[] respBody = extractBody(response);
            if (respBody != null && respBody.length >= 9) {
                long timestamp = 0;
                for (int i = 0; i < 8; i++) {
                    timestamp = (timestamp << 8) | (respBody[i] & 0xFF);
                }
                int hostNo = respBody[8] & 0xFF;
                log.info("[testAuth][认证成功！时间戳: {}，主机号: {}", timestamp, hostNo);
            } else {
                log.warn("[testAuth][应答 body 长度不足: {}]", respBody == null ? 0 : respBody.length);
            }
        } finally {
            socket.close();
        }
    }

    // ===================== 心跳测试 =====================

    /**
     * 心跳测试
     * <p>
     * 发送心跳帧：帧头 + 主机标识 + 0x05 + 0000 + 帧尾（body 为空）
     * 期望收到应答帧：帧头 + 主机标识 + 0x05 + 0000 + 帧尾（body 为空）
     */
    @Test
    public void testHeartbeat() throws Exception {
        log.info("========== 心跳测试 ==========");

        // 1. 构建心跳帧（body 为空）
        Buffer frame = buildFrame(HOST_ID, ACTION_HEARTBEAT, new byte[0]);
        log.info("[testHeartbeat][发送心跳帧: {}]", frameToHex(frame));

        // 2. 连接并发送
        NetSocket socket = connect().get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
        try {
            CompletableFuture<Buffer> responseFuture = new CompletableFuture<>();
            socket.handler(responseFuture::complete);

            socket.write(frame);

            // 3. 接收应答
            Buffer response = responseFuture.get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
            log.info("[testHeartbeat][收到应答帧: {}]", responseToHex(response));
            log.info("[testHeartbeat][心跳测试完成]");
        } finally {
            socket.close();
        }
    }

    // ===================== 火警上报测试 =====================

    /**
     * 火警上报测试
     * <p>
     * 发送事件帧：帧头 + 主机标识 + 0x02 + body长度 + 事件类型(2B) + 设备地址(2B) + 上报内容 + 帧尾
     * 期望收到应答帧：帧头 + 主机标识 + 0x05 + 0000 + 帧尾
     */
    @Test
    public void testFireAlarm() throws Exception {
        log.info("========== 火警上报测试 ==========");

        // 1. 先认证
        NetSocket socket = connect().get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
        try {
            authenticate(socket);

            // 2. 构建火警事件 body
            // 事件类型(2B) + 设备地址(2B) + 上报内容
            byte[] eventBody = buildEventBody(EVENT_ALARM, 0x0000, buildTaiheanContent("02412022", "01"));
            Buffer frame = buildFrame(HOST_ID, ACTION_EVENT, eventBody);
            log.info("[testFireAlarm][发送火警帧: {}]", frameToHex(frame));

            // 3. 发送并接收应答
            CompletableFuture<Buffer> responseFuture = new CompletableFuture<>();
            socket.handler(responseFuture::complete);
            socket.write(frame);

            Buffer response = responseFuture.get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
            log.info("[testFireAlarm][收到应答帧: {}]", responseToHex(response));
            log.info("[testFireAlarm][火警上报测试完成]");
        } finally {
            socket.close();
        }
    }

    // ===================== 故障上报测试 =====================

    /**
     * 故障上报测试
     */
    @Test
    public void testFault() throws Exception {
        log.info("========== 故障上报测试 ==========");

        NetSocket socket = connect().get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
        try {
            authenticate(socket);

            // 故障事件：事件类型 0x0002
            byte[] eventBody = buildEventBody(EVENT_FAULT, 0x0001, buildTaiheanContent("02412022", "01"));
            Buffer frame = buildFrame(HOST_ID, ACTION_EVENT, eventBody);
            log.info("[testFault][发送故障帧: {}]", frameToHex(frame));

            CompletableFuture<Buffer> responseFuture = new CompletableFuture<>();
            socket.handler(responseFuture::complete);
            socket.write(frame);

            Buffer response = responseFuture.get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
            log.info("[testFault][收到应答帧: {}]", responseToHex(response));
            log.info("[testFault][故障上报测试完成]");
        } finally {
            socket.close();
        }
    }

    // ===================== 故障恢复上报测试 =====================

    /**
     * 故障恢复上报测试
     */
    @Test
    public void testFaultRecover() throws Exception {
        log.info("========== 故障恢复上报测试 ==========");

        NetSocket socket = connect().get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
        try {
            authenticate(socket);

            // 故障恢复事件：事件类型 0x0001
            byte[] eventBody = buildEventBody(EVENT_FAULT_RECOVER, 0x0001, buildTaiheanContent("02412022", "01"));
            Buffer frame = buildFrame(HOST_ID, ACTION_EVENT, eventBody);
            log.info("[testFaultRecover][发送故障恢复帧: {}]", frameToHex(frame));

            CompletableFuture<Buffer> responseFuture = new CompletableFuture<>();
            socket.handler(responseFuture::complete);
            socket.write(frame);

            Buffer response = responseFuture.get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
            log.info("[testFaultRecover][收到应答帧: {}]", responseToHex(response));
            log.info("[testFaultRecover][故障恢复上报测试完成]");
        } finally {
            socket.close();
        }
    }

    // ===================== 完整流程测试 =====================

    /**
     * 完整流程测试：认证 → 心跳 → 火警 → 故障 → 故障恢复
     * <p>
     * 模拟真实终端的完整通信流程
     */
    @Test
    public void testFullFlow() throws Exception {
        log.info("========== 完整流程测试 ==========");

        NetSocket socket = connect().get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
        try {
            // 1. 认证
            log.info("[testFullFlow][步骤1: 注册认证]");
            authenticate(socket);
            log.info("[testFullFlow][认证完成]");

            // 2. 心跳
            log.info("[testFullFlow][步骤2: 心跳]");
            sendAndReceive(socket, buildFrame(HOST_ID, ACTION_HEARTBEAT, new byte[0]));
            log.info("[testFullFlow][心跳完成]");

            // 3. 火警上报
            log.info("[testFullFlow][步骤3: 火警上报]");
            byte[] alarmBody = buildEventBody(EVENT_ALARM, 0x0000, buildTaiheanContent("02412022", "01"));
            sendAndReceive(socket, buildFrame(HOST_ID, ACTION_EVENT, alarmBody));
            log.info("[testFullFlow][火警上报完成]");

            // 4. 故障上报
            log.info("[testFullFlow][步骤4: 故障上报]");
            byte[] faultBody = buildEventBody(EVENT_FAULT, 0x0001, buildTaiheanContent("02412022", "01"));
            sendAndReceive(socket, buildFrame(HOST_ID, ACTION_EVENT, faultBody));
            log.info("[testFullFlow][故障上报完成]");

            // 5. 故障恢复
            log.info("[testFullFlow][步骤5: 故障恢复]");
            byte[] recoverBody = buildEventBody(EVENT_FAULT_RECOVER, 0x0001, buildTaiheanContent("02412022", "01"));
            sendAndReceive(socket, buildFrame(HOST_ID, ACTION_EVENT, recoverBody));
            log.info("[testFullFlow][故障恢复完成]");

            log.info("[testFullFlow][========== 完整流程测试全部通过 ==========]");
        } finally {
            socket.close();
        }
    }

    // ===================== 辅助方法 =====================

    /**
     * 建立 TCP 连接
     */
    private CompletableFuture<NetSocket> connect() {
        CompletableFuture<NetSocket> future = new CompletableFuture<>();
        netClient.connect(SERVER_PORT, SERVER_HOST)
                .onSuccess(future::complete)
                .onFailure(future::completeExceptionally);
        return future;
    }

    /**
     * 执行认证
     */
    private void authenticate(NetSocket socket) throws Exception {
        byte[] macBytes = HexUtil.decodeHex(DEVICE_MAC);
        byte[] authBody = new byte[7];
        System.arraycopy(macBytes, 0, authBody, 0, 6);
        authBody[6] = (byte) DEVICE_VERSION;

        Buffer frame = buildFrame(HOST_ID, ACTION_AUTH, authBody);
        sendAndReceive(socket, frame);
    }

    /**
     * 发送帧并等待应答
     */
    private Buffer sendAndReceive(NetSocket socket, Buffer frame) throws Exception {
        CompletableFuture<Buffer> responseFuture = new CompletableFuture<>();
        socket.handler(responseFuture::complete);
        socket.write(frame);
        return responseFuture.get(TIMEOUT_MS, TimeUnit.MILLISECONDS);
    }

    /**
     * 构建协议帧
     * <p>
     * 帧结构：帧头(7A79) + 主机标识(1B,可选) + 动作(1B) + body长度(2B大端) + body + 帧尾(6C)
     *
     * @param hostId 主机标识（null 表示无主机标识，如青鸟）
     * @param action 设备动作
     * @param body   body 内容
     * @return 编码后的 Buffer
     */
    private Buffer buildFrame(Byte hostId, byte action, byte[] body) {
        Buffer buffer = Buffer.buffer();
        // 帧头
        buffer.appendByte(FRAME_HEADER_0);
        buffer.appendByte(FRAME_HEADER_1);
        // 主机标识（如有）
        if (hostId != null) {
            buffer.appendByte(hostId);
        }
        // 设备动作
        buffer.appendByte(action);
        // body 长度（2 字节大端）
        int bodyLen = (body == null) ? 0 : body.length;
        buffer.appendByte((byte) ((bodyLen >> 8) & 0xFF));
        buffer.appendByte((byte) (bodyLen & 0xFF));
        // body
        if (body != null && body.length > 0) {
            buffer.appendBytes(body);
        }
        // 帧尾
        buffer.appendByte(FRAME_TAIL);
        return buffer;
    }

    /**
     * 构建事件上报 body
     * <p>
     * body = 事件类型(2B 大端) + 设备地址(2B 大端) + 上报内容
     *
     * @param eventType    事件类型
     * @param deviceAddr   设备地址
     * @param content      上报内容
     * @return 事件 body 字节
     */
    private byte[] buildEventBody(short eventType, int deviceAddr, byte[] content) {
        int totalLen = 2 + 2 + (content == null ? 0 : content.length);
        byte[] body = new byte[totalLen];
        // 事件类型 2B 大端
        body[0] = (byte) ((eventType >> 8) & 0xFF);
        body[1] = (byte) (eventType & 0xFF);
        // 设备地址 2B 大端
        body[2] = (byte) ((deviceAddr >> 8) & 0xFF);
        body[3] = (byte) (deviceAddr & 0xFF);
        // 上报内容
        if (content != null && content.length > 0) {
            System.arraycopy(content, 0, body, 4, content.length);
        }
        return body;
    }

    /**
     * 构建泰和安主机上报内容
     * <p>
     * 内容 = 二次码(4B) + 部件类型(1B)
     *
     * @param secondaryCodeHex 二次码（hex 字符串，如 "02412022"）
     * @param partTypeHex      部件类型（hex 字符串，如 "01"）
     * @return 内容字节
     */
    private byte[] buildTaiheanContent(String secondaryCodeHex, String partTypeHex) {
        byte[] secBytes = HexUtil.decodeHex(secondaryCodeHex);
        byte[] partBytes = HexUtil.decodeHex(partTypeHex);
        byte[] content = new byte[secBytes.length + partBytes.length];
        System.arraycopy(secBytes, 0, content, 0, secBytes.length);
        System.arraycopy(partBytes, 0, content, secBytes.length, partBytes.length);
        return content;
    }

    /**
     * 从应答帧中提取 body
     * <p>
     * 解析帧结构：帧头(2B) + [主机标识(1B)] + 动作(1B) + body长度(2B) + body + 帧尾(1B)
     *
     * @param frame 应答帧
     * @return body 字节（解析失败返回 null）
     */
    private byte[] extractBody(Buffer frame) {
        byte[] data = frame.getBytes();
        if (data.length < 7) {
            return null;
        }
        int pos = 0;
        // 跳过帧头 2B
        if (data[pos] != FRAME_HEADER_0 || data[pos + 1] != FRAME_HEADER_1) {
            return null;
        }
        pos += 2;
        // 判断主机标识
        byte b1 = data[pos];
        if (b1 == (byte) 0xFC || b1 == (byte) 0xFD || b1 == (byte) 0xFE || b1 == (byte) 0xFF) {
            pos++; // 跳过主机标识
        }
        // 跳过动作 1B
        pos++;
        // 读取 body 长度 2B 大端
        if (pos + 2 > data.length) {
            return null;
        }
        int bodyLen = ((data[pos] & 0xFF) << 8) | (data[pos + 1] & 0xFF);
        pos += 2;
        // 提取 body
        if (pos + bodyLen > data.length) {
            return null;
        }
        byte[] body = new byte[bodyLen];
        System.arraycopy(data, pos, body, 0, bodyLen);
        return body;
    }

    /**
     * 将帧 Buffer 转为可读的 hex 字符串
     */
    private String frameToHex(Buffer frame) {
        return HexUtil.encodeHexStr(frame.getBytes()).toUpperCase();
    }

    /**
     * 将应答 Buffer 转为可读的 hex 字符串
     */
    private String responseToHex(Buffer response) {
        return HexUtil.encodeHexStr(response.getBytes()).toUpperCase();
    }

}
