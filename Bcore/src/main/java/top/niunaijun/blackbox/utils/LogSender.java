package top.niunaijun.blackbox.utils;

import java.io.File;

// MuseBox safe version: log upload disabled entirely.
// Original LogSender posted log files to logs-sender-api.vercel.app
// with a Telegram chat ID. That endpoint is removed here - send()
// does nothing and never opens a network connection.
public class LogSender {
    private static final String TAG = "LogSender";

    public static String send(String chatId, File logFile, String caption) {
        Slog.w(TAG, "Log upload disabled in MuseBox safe build");
        return "disabled";
    }
}
