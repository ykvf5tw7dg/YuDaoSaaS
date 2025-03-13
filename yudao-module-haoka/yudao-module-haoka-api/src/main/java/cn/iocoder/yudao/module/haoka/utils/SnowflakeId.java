package cn.iocoder.yudao.module.haoka.utils;

public class SnowflakeId {

    // 起始的时间戳（毫秒）
    private final static long START_TIMESTAMP = 1609459200000L; // 2021-01-01 00:00:00

    // 每一部分占用的位数
    private final static long MACHINE_ID_BITS = 10L; // 机器ID占用的位数
    private final static long SEQUENCE_BITS = 12L; // 序列号占用的位数

    // 每一部分的最大值
    private final static long MAX_MACHINE_ID = ~(-1L << MACHINE_ID_BITS); // 机器ID最大值
    private final static long MAX_SEQUENCE = ~(-1L << SEQUENCE_BITS); // 序列号最大值

    // 每一部分向左的位移
    private final static long MACHINE_ID_SHIFT = SEQUENCE_BITS; // 机器ID左移位数
    private final static long TIMESTAMP_SHIFT = SEQUENCE_BITS + MACHINE_ID_BITS; // 时间戳左移位数

    private final long machineId; // 机器ID
    private long sequence = 0L; // 序列号
    private long lastTimestamp = -1L; // 上一次生成ID的时间戳


    public SnowflakeId() {
        this.machineId = 1L;
    }

    /**
     * 构造函数
     *
     * @param machineId 机器ID (0~1023)
     */
    public SnowflakeId(long machineId) {
        if (machineId > MAX_MACHINE_ID || machineId < 0) {
            throw new IllegalArgumentException("MachineId can't be greater than " + MAX_MACHINE_ID + " or less than 0");
        }
        this.machineId = machineId;
    }

    /**
     * 生成下一个ID
     *
     * @return 生成的ID
     */
    public synchronized long nextId() {
        long currentTimestamp = getCurrentTimestamp();

        // 如果当前时间小于上一次生成ID的时间戳，说明系统时钟回退过，抛出异常
        if (currentTimestamp < lastTimestamp) {
            throw new RuntimeException("Clock moved backwards. Refusing to generate id for " + (lastTimestamp - currentTimestamp) + " milliseconds");
        }

        // 如果是同一时间生成的，则进行序列号自增
        if (currentTimestamp == lastTimestamp) {
            sequence = (sequence + 1) & MAX_SEQUENCE;
            // 如果序列号溢出，则等待下一毫秒
            if (sequence == 0) {
                currentTimestamp = getNextMillisecond();
            }
        } else {
            // 时间戳改变，序列号重置
            sequence = 0L;
        }

        // 更新上一次生成ID的时间戳
        lastTimestamp = currentTimestamp;

        // 生成ID
        return (currentTimestamp - START_TIMESTAMP) << TIMESTAMP_SHIFT // 时间戳部分
                | machineId << MACHINE_ID_SHIFT // 机器ID部分
                | sequence; // 序列号部分
    }

    /**
     * 获取当前时间戳（毫秒）
     *
     * @return 当前时间戳
     */
    private long getCurrentTimestamp() {
        return System.currentTimeMillis();
    }

    /**
     * 获取下一毫秒的时间戳
     *
     * @return 下一毫秒的时间戳
     */
    private long getNextMillisecond() {
        long timestamp = getCurrentTimestamp();
        while (timestamp <= lastTimestamp) {
            timestamp = getCurrentTimestamp();
        }
        return timestamp;
    }

    private static final SnowflakeId SHARE = new SnowflakeId();

    public static long generate() {
        return SHARE.nextId();
    }

}
