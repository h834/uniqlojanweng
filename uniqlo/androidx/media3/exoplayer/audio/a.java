package androidx.media3.exoplayer.audio;

import android.os.Handler;
import androidx.media3.common.i;
import h2.d0;
import h2.f;
import h2.g;
import i.q;

/* compiled from: AudioRendererEventListener.java */
/* loaded from: classes.dex */
public interface a {

    /* compiled from: AudioRendererEventListener.java */
    /* renamed from: androidx.media3.exoplayer.audio.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0041a {

        /* renamed from: a, reason: collision with root package name */
        public final Handler f4468a;

        /* renamed from: b, reason: collision with root package name */
        public final a f4469b;

        public C0041a(Handler handler, d0.b bVar) {
            this.f4468a = handler;
            this.f4469b = bVar;
        }

        public final void a(f fVar) {
            synchronized (fVar) {
            }
            Handler handler = this.f4468a;
            if (handler != null) {
                handler.post(new q(2, this, fVar));
            }
        }
    }

    default void h(String str) {
    }

    default void l(boolean z10) {
    }

    default void m(f fVar) {
    }

    default void n(Exception exc) {
    }

    default void o(long j10) {
    }

    default void p(Exception exc) {
    }

    default void t(f fVar) {
    }

    default void f(i iVar, g gVar) {
    }

    default void i(long j10, int i10, long j11) {
    }

    default void w(long j10, long j11, String str) {
    }
}
