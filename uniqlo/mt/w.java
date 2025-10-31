package mt;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RealBufferedSink.kt */
/* loaded from: classes2.dex */
public final class w implements i {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final b0 f23769a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final g f23770b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f23771c;

    public w(@NotNull b0 sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f23769a = sink;
        this.f23770b = new g();
    }

    @Override // mt.b0
    public final void A(@NotNull g source, long j10) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.f23771c) {
            this.f23770b.A(source, j10);
            F();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // mt.i
    @NotNull
    public final i A0(long j10) {
        if (!this.f23771c) {
            this.f23770b.O0(j10);
            F();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // mt.i
    @NotNull
    public final i F() {
        if (!this.f23771c) {
            g gVar = this.f23770b;
            long h02 = gVar.h0();
            if (h02 > 0) {
                this.f23769a.A(gVar, h02);
            }
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // mt.i
    @NotNull
    public final i Q(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (!this.f23771c) {
            this.f23770b.U0(string);
            F();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // mt.i
    public final long T(@NotNull d0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = 0;
        while (true) {
            long N = ((r) source).N(this.f23770b, 8192L);
            if (N != -1) {
                j10 += N;
                F();
            } else {
                return j10;
            }
        }
    }

    @Override // mt.i
    @NotNull
    public final i Y(long j10) {
        if (!this.f23771c) {
            this.f23770b.P0(j10);
            F();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // mt.b0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b0 b0Var = this.f23769a;
        if (!this.f23771c) {
            try {
                g gVar = this.f23770b;
                long j10 = gVar.f23741b;
                if (j10 > 0) {
                    b0Var.A(gVar, j10);
                }
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                b0Var.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                }
            }
            this.f23771c = true;
            if (th != null) {
                throw th;
            }
        }
    }

    @Override // mt.i
    @NotNull
    public final g d() {
        return this.f23770b;
    }

    @Override // mt.b0
    @NotNull
    public final e0 e() {
        return this.f23769a.e();
    }

    @Override // mt.i, mt.b0, java.io.Flushable
    public final void flush() {
        if (!this.f23771c) {
            g gVar = this.f23770b;
            long j10 = gVar.f23741b;
            b0 b0Var = this.f23769a;
            if (j10 > 0) {
                b0Var.A(gVar, j10);
            }
            b0Var.flush();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f23771c;
    }

    @Override // mt.i
    @NotNull
    public final i p(@NotNull k byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        if (!this.f23771c) {
            this.f23770b.M0(byteString);
            F();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public final String toString() {
        return "buffer(" + this.f23769a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(@NotNull ByteBuffer source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.f23771c) {
            int write = this.f23770b.write(source);
            F();
            return write;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // mt.i
    @NotNull
    public final i writeByte(int i10) {
        if (!this.f23771c) {
            this.f23770b.N0(i10);
            F();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // mt.i
    @NotNull
    public final i writeInt(int i10) {
        if (!this.f23771c) {
            this.f23770b.Q0(i10);
            F();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // mt.i
    @NotNull
    public final i writeShort(int i10) {
        if (!this.f23771c) {
            this.f23770b.R0(i10);
            F();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // mt.i
    @NotNull
    public final i write(@NotNull byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.f23771c) {
            this.f23770b.m4write(source);
            F();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // mt.i
    @NotNull
    public final i write(@NotNull byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.f23771c) {
            this.f23770b.m5write(source, i10, i11);
            F();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }
}
