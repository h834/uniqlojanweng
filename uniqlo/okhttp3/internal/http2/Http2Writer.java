package okhttp3.internal.http2;

import com.google.android.gms.common.api.a;
import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.g;
import mt.i;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import org.jetbrains.annotations.NotNull;
import zr.k;

/* compiled from: Http2Writer.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Http2Writer implements Closeable {

    /* renamed from: i, reason: collision with root package name */
    public static final Logger f26535i;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final i f26536a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f26537b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final g f26538c;

    /* renamed from: d, reason: collision with root package name */
    public int f26539d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f26540e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final Hpack.Writer f26541f;

    /* compiled from: Http2Writer.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    static {
        new Companion(0);
        f26535i = Logger.getLogger(Http2.class.getName());
    }

    public Http2Writer(@NotNull i sink, boolean z10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f26536a = sink;
        this.f26537b = z10;
        g gVar = new g();
        this.f26538c = gVar;
        this.f26539d = 16384;
        this.f26541f = new Hpack.Writer(gVar);
    }

    public final synchronized void C(int i10, @NotNull ErrorCode errorCode, @NotNull byte[] debugData) {
        boolean z10;
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(debugData, "debugData");
        if (!this.f26540e) {
            boolean z11 = false;
            if (errorCode.getHttpCode() != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h(0, debugData.length + 8, 7, 0);
                this.f26536a.writeInt(i10);
                this.f26536a.writeInt(errorCode.getHttpCode());
                if (debugData.length == 0) {
                    z11 = true;
                }
                if (!z11) {
                    this.f26536a.write(debugData);
                }
                this.f26536a.flush();
            } else {
                throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void M(int i10, @NotNull ErrorCode errorCode) {
        boolean z10;
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        if (!this.f26540e) {
            if (errorCode.getHttpCode() != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h(i10, 4, 3, 0);
                this.f26536a.writeInt(errorCode.getHttpCode());
                this.f26536a.flush();
            } else {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void a(@NotNull Settings peerSettings) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(peerSettings, "peerSettings");
        if (!this.f26540e) {
            int i12 = this.f26539d;
            int i13 = peerSettings.f26551a;
            if ((i13 & 32) != 0) {
                i12 = peerSettings.f26552b[5];
            }
            this.f26539d = i12;
            if ((i13 & 2) != 0) {
                i10 = peerSettings.f26552b[1];
            } else {
                i10 = -1;
            }
            if (i10 != -1) {
                Hpack.Writer writer = this.f26541f;
                if ((i13 & 2) != 0) {
                    i11 = peerSettings.f26552b[1];
                } else {
                    i11 = -1;
                }
                writer.getClass();
                int min = Math.min(i11, 16384);
                int i14 = writer.f26423e;
                if (i14 != min) {
                    if (min < i14) {
                        writer.f26421c = Math.min(writer.f26421c, min);
                    }
                    writer.f26422d = true;
                    writer.f26423e = min;
                    int i15 = writer.f26426i;
                    if (min < i15) {
                        if (min == 0) {
                            k.f(writer.f26424f, null);
                            writer.f26425g = writer.f26424f.length - 1;
                            writer.h = 0;
                            writer.f26426i = 0;
                        } else {
                            writer.a(i15 - min);
                        }
                    }
                }
            }
            h(0, 0, 4, 1);
            this.f26536a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f26540e = true;
        this.f26536a.close();
    }

    public final void d0(int i10, long j10) {
        int i11;
        while (j10 > 0) {
            long min = Math.min(this.f26539d, j10);
            j10 -= min;
            int i12 = (int) min;
            if (j10 == 0) {
                i11 = 4;
            } else {
                i11 = 0;
            }
            h(i10, i12, 9, i11);
            this.f26536a.A(this.f26538c, min);
        }
    }

    public final synchronized void f(int i10, long j10) {
        boolean z10;
        if (!this.f26540e) {
            if (j10 != 0 && j10 <= 2147483647L) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h(i10, 4, 8, 0);
                this.f26536a.writeInt((int) j10);
                this.f26536a.flush();
            } else {
                throw new IllegalArgumentException(Intrinsics.i(Long.valueOf(j10), "windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: ").toString());
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final synchronized void g(int i10, int i11, boolean z10) {
        int i12;
        if (!this.f26540e) {
            if (z10) {
                i12 = 1;
            } else {
                i12 = 0;
            }
            h(0, 8, 6, i12);
            this.f26536a.writeInt(i10);
            this.f26536a.writeInt(i11);
            this.f26536a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public final void h(int i10, int i11, int i12, int i13) {
        boolean z10;
        Level level = Level.FINE;
        Logger logger = f26535i;
        boolean z11 = false;
        if (logger.isLoggable(level)) {
            Http2.f26427a.getClass();
            logger.fine(Http2.a(false, i10, i11, i12, i13));
        }
        if (i11 <= this.f26539d) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if ((Integer.MIN_VALUE & i10) == 0) {
                z11 = true;
            }
            if (z11) {
                byte[] bArr = Util.f26162a;
                i iVar = this.f26536a;
                Intrinsics.checkNotNullParameter(iVar, "<this>");
                iVar.writeByte((i11 >>> 16) & 255);
                iVar.writeByte((i11 >>> 8) & 255);
                iVar.writeByte(i11 & 255);
                iVar.writeByte(i12 & 255);
                iVar.writeByte(i13 & 255);
                iVar.writeInt(i10 & a.e.API_PRIORITY_OTHER);
                return;
            }
            throw new IllegalArgumentException(Intrinsics.i(Integer.valueOf(i10), "reserved bit set: ").toString());
        }
        throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f26539d + ": " + i11).toString());
    }

    public final synchronized void w(boolean z10, int i10, g gVar, int i11) {
        if (!this.f26540e) {
            h(i10, i11, 0, z10 ? 1 : 0);
            if (i11 > 0) {
                Intrinsics.c(gVar);
                this.f26536a.A(gVar, i11);
            }
        } else {
            throw new IOException("closed");
        }
    }
}
