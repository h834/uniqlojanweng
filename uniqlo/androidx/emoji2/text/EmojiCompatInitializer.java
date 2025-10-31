package androidx.emoji2.text;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.emoji2.text.d;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.k;
import androidx.lifecycle.r;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import r0.l;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements u4.b<Boolean> {

    /* loaded from: classes.dex */
    public static class a extends d.c {
        public a(Context context) {
            super(new b(context));
            this.f3263b = 1;
        }
    }

    /* loaded from: classes.dex */
    public static class b implements d.g {

        /* renamed from: a, reason: collision with root package name */
        public final Context f3246a;

        public b(Context context) {
            this.f3246a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.d.g
        public final void a(@NonNull d.h hVar) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new n1.a("EmojiCompatInitializer"));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            threadPoolExecutor.execute(new n1.d(0, this, hVar, threadPoolExecutor));
        }
    }

    /* loaded from: classes.dex */
    public static class c implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            boolean z10;
            try {
                int i10 = l.f28965a;
                l.a.a("EmojiCompat.EmojiCompatInitializer.run");
                if (d.f3251j != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    d.a().c();
                }
                l.a.b();
            } catch (Throwable th2) {
                int i11 = l.f28965a;
                l.a.b();
                throw th2;
            }
        }
    }

    @Override // u4.b
    @NonNull
    public final List<Class<? extends u4.b<?>>> a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // u4.b
    @NonNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Boolean b(@NonNull Context context) {
        Object obj;
        a aVar = new a(context);
        if (d.f3251j == null) {
            synchronized (d.f3250i) {
                if (d.f3251j == null) {
                    d.f3251j = new d(aVar);
                }
            }
        }
        u4.a c10 = u4.a.c(context);
        c10.getClass();
        synchronized (u4.a.f32046e) {
            try {
                obj = c10.f32047a.get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = c10.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        k lifecycle = ((r) obj).getLifecycle();
        lifecycle.a(new n1.c(this, lifecycle));
        return Boolean.TRUE;
    }
}
