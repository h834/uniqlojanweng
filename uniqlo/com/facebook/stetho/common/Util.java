package com.facebook.stetho.common;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class Util {
    public static void awaitUninterruptibly(CountDownLatch countDownLatch) {
        while (true) {
            try {
                countDownLatch.await();
                return;
            } catch (InterruptedException unused) {
            }
        }
    }

    public static void close(Closeable closeable, boolean z10) {
        if (closeable != null) {
            if (z10) {
                try {
                    closeable.close();
                    return;
                } catch (IOException e10) {
                    LogUtil.e(e10, "Hiding IOException because another is pending");
                    return;
                }
            }
            closeable.close();
        }
    }

    public static void copy(InputStream inputStream, OutputStream outputStream, byte[] bArr) {
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    public static <T> T getUninterruptibly(Future<T> future, long j10, TimeUnit timeUnit) {
        long millis = timeUnit.toMillis(j10);
        while (true) {
            try {
                return future.get(millis, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
                millis -= System.currentTimeMillis() - System.currentTimeMillis();
            }
        }
    }

    public static void joinUninterruptibly(Thread thread) {
        while (true) {
            try {
                thread.join();
                return;
            } catch (InterruptedException unused) {
            }
        }
    }

    public static String readAsUTF8(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        copy(inputStream, byteArrayOutputStream, new byte[1024]);
        return byteArrayOutputStream.toString(Utf8Charset.NAME);
    }

    public static void sleepUninterruptibly(long j10) {
        long currentTimeMillis = System.currentTimeMillis();
        do {
            try {
                Thread.sleep(j10);
                return;
            } catch (InterruptedException unused) {
                j10 -= System.currentTimeMillis() - currentTimeMillis;
            }
        } while (j10 > 0);
    }

    public static void throwIf(boolean z10) {
        if (!z10) {
        } else {
            throw new IllegalStateException();
        }
    }

    public static void throwIfNot(boolean z10) {
        if (!z10) {
            throw new IllegalStateException();
        }
    }

    public static void throwIfNotNull(Object obj) {
        if (obj == null) {
        } else {
            throw new IllegalStateException();
        }
    }

    public static <T> T throwIfNull(T t7) {
        t7.getClass();
        return t7;
    }

    public static void throwIfNot(boolean z10, String str, Object... objArr) {
        if (!z10) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }

    public static <T1, T2> void throwIfNull(T1 t1, T2 t22) {
        throwIfNull(t1);
        throwIfNull(t22);
    }

    public static <T1, T2, T3> void throwIfNull(T1 t1, T2 t22, T3 t32) {
        throwIfNull(t1);
        throwIfNull(t22);
        throwIfNull(t32);
    }

    public static <T> T getUninterruptibly(Future<T> future) {
        while (true) {
            try {
                return future.get();
            } catch (InterruptedException unused) {
            }
        }
    }
}
