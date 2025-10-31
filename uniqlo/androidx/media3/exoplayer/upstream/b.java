package androidx.media3.exoplayer.upstream;

import ac.g;
import java.io.IOException;

/* compiled from: LoadErrorHandlingPolicy.java */
/* loaded from: classes.dex */
public interface b {

    /* compiled from: LoadErrorHandlingPolicy.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f5222a;

        /* renamed from: b, reason: collision with root package name */
        public final int f5223b;

        /* renamed from: c, reason: collision with root package name */
        public final int f5224c;

        /* renamed from: d, reason: collision with root package name */
        public final int f5225d;

        public a(int i10, int i11, int i12, int i13) {
            this.f5222a = i10;
            this.f5223b = i11;
            this.f5224c = i12;
            this.f5225d = i13;
        }

        public final boolean a(int i10) {
            if (i10 == 1) {
                if (this.f5222a - this.f5223b <= 1) {
                    return false;
                }
            } else if (this.f5224c - this.f5225d <= 1) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: LoadErrorHandlingPolicy.java */
    /* renamed from: androidx.media3.exoplayer.upstream.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0052b {

        /* renamed from: a, reason: collision with root package name */
        public final int f5226a;

        /* renamed from: b, reason: collision with root package name */
        public final long f5227b;

        public C0052b(int i10, long j10) {
            boolean z10;
            if (j10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            g.c(z10);
            this.f5226a = i10;
            this.f5227b = j10;
        }
    }

    /* compiled from: LoadErrorHandlingPolicy.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final IOException f5228a;

        /* renamed from: b, reason: collision with root package name */
        public final int f5229b;

        public c(IOException iOException, int i10) {
            this.f5228a = iOException;
            this.f5229b = i10;
        }
    }

    long a(c cVar);

    int b(int i10);

    C0052b c(a aVar, c cVar);
}
