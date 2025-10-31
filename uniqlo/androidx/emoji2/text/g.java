package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.emoji2.text.d;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import s0.l;
import s0.m;

/* compiled from: FontRequestEmojiCompatConfig.java */
/* loaded from: classes.dex */
public final class g extends d.c {

    /* renamed from: d, reason: collision with root package name */
    public static final a f3278d = new a();

    /* compiled from: FontRequestEmojiCompatConfig.java */
    /* loaded from: classes.dex */
    public static class a {
    }

    /* compiled from: FontRequestEmojiCompatConfig.java */
    /* loaded from: classes.dex */
    public static class b implements d.g {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final Context f3279a;

        /* renamed from: b, reason: collision with root package name */
        @NonNull
        public final s0.f f3280b;

        /* renamed from: c, reason: collision with root package name */
        @NonNull
        public final a f3281c;

        /* renamed from: d, reason: collision with root package name */
        @NonNull
        public final Object f3282d;

        /* renamed from: e, reason: collision with root package name */
        public Handler f3283e;

        /* renamed from: f, reason: collision with root package name */
        public Executor f3284f;

        /* renamed from: g, reason: collision with root package name */
        public ThreadPoolExecutor f3285g;
        public d.h h;

        public b(@NonNull Context context, @NonNull s0.f fVar) {
            a aVar = g.f3278d;
            this.f3282d = new Object();
            if (context != null) {
                this.f3279a = context.getApplicationContext();
                this.f3280b = fVar;
                this.f3281c = aVar;
                return;
            }
            throw new NullPointerException("Context cannot be null");
        }

        @Override // androidx.emoji2.text.d.g
        public final void a(@NonNull d.h hVar) {
            synchronized (this.f3282d) {
                this.h = hVar;
            }
            c();
        }

        public final void b() {
            synchronized (this.f3282d) {
                this.h = null;
                Handler handler = this.f3283e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f3283e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f3285g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f3284f = null;
                this.f3285g = null;
            }
        }

        public final void c() {
            synchronized (this.f3282d) {
                if (this.h == null) {
                    return;
                }
                if (this.f3284f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new n1.a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f3285g = threadPoolExecutor;
                    this.f3284f = threadPoolExecutor;
                }
                this.f3284f.execute(new n1.g(this, 0));
            }
        }

        public final m d() {
            try {
                a aVar = this.f3281c;
                Context context = this.f3279a;
                s0.f fVar = this.f3280b;
                aVar.getClass();
                l a10 = s0.e.a(context, fVar);
                int i10 = a10.f30259a;
                if (i10 == 0) {
                    m[] mVarArr = a10.f30260b;
                    if (mVarArr != null && mVarArr.length != 0) {
                        return mVarArr[0];
                    }
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                throw new RuntimeException(androidx.activity.b.c("fetchFonts failed (", i10, ")"));
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }
    }

    public g(@NonNull Context context, @NonNull s0.f fVar) {
        super(new b(context, fVar));
    }
}
