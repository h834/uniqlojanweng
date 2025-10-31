package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.k;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnBackPressedDispatcher.kt */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f2064a;

    /* renamed from: b, reason: collision with root package name */
    public final u0.a<Boolean> f2065b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final zr.h<p> f2066c;

    /* renamed from: d, reason: collision with root package name */
    public p f2067d;

    /* renamed from: e, reason: collision with root package name */
    public final OnBackInvokedCallback f2068e;

    /* renamed from: f, reason: collision with root package name */
    public OnBackInvokedDispatcher f2069f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2070g;
    public boolean h;

    /* compiled from: OnBackPressedDispatcher.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f2071a = new a();

        @NotNull
        public final OnBackInvokedCallback a(@NotNull Function0<Unit> onBackInvoked) {
            Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
            return new v(onBackInvoked, 0);
        }

        public final void b(@NotNull Object dispatcher, int i10, @NotNull Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) callback);
        }

        public final void c(@NotNull Object dispatcher, @NotNull Object callback) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((OnBackInvokedDispatcher) dispatcher).unregisterOnBackInvokedCallback((OnBackInvokedCallback) callback);
        }
    }

    /* compiled from: OnBackPressedDispatcher.kt */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f2072a = new b();

        /* compiled from: OnBackPressedDispatcher.kt */
        /* loaded from: classes.dex */
        public static final class a implements OnBackAnimationCallback {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Function1<androidx.activity.c, Unit> f2073a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Function1<androidx.activity.c, Unit> f2074b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Function0<Unit> f2075c;

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Function0<Unit> f2076d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super androidx.activity.c, Unit> function1, Function1<? super androidx.activity.c, Unit> function12, Function0<Unit> function0, Function0<Unit> function02) {
                this.f2073a = function1;
                this.f2074b = function12;
                this.f2075c = function0;
                this.f2076d = function02;
            }

            @Override // android.window.OnBackAnimationCallback
            public final void onBackCancelled() {
                this.f2076d.invoke();
            }

            @Override // android.window.OnBackInvokedCallback
            public final void onBackInvoked() {
                this.f2075c.invoke();
            }

            @Override // android.window.OnBackAnimationCallback
            public final void onBackProgressed(@NotNull BackEvent backEvent) {
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                this.f2074b.invoke(new androidx.activity.c(backEvent));
            }

            @Override // android.window.OnBackAnimationCallback
            public final void onBackStarted(@NotNull BackEvent backEvent) {
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                this.f2073a.invoke(new androidx.activity.c(backEvent));
            }
        }

        @NotNull
        public final OnBackInvokedCallback a(@NotNull Function1<? super androidx.activity.c, Unit> onBackStarted, @NotNull Function1<? super androidx.activity.c, Unit> onBackProgressed, @NotNull Function0<Unit> onBackInvoked, @NotNull Function0<Unit> onBackCancelled) {
            Intrinsics.checkNotNullParameter(onBackStarted, "onBackStarted");
            Intrinsics.checkNotNullParameter(onBackProgressed, "onBackProgressed");
            Intrinsics.checkNotNullParameter(onBackInvoked, "onBackInvoked");
            Intrinsics.checkNotNullParameter(onBackCancelled, "onBackCancelled");
            return new a(onBackStarted, onBackProgressed, onBackInvoked, onBackCancelled);
        }
    }

    /* compiled from: OnBackPressedDispatcher.kt */
    /* loaded from: classes.dex */
    public final class c implements androidx.lifecycle.p, androidx.activity.d {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final androidx.lifecycle.k f2077a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final p f2078b;

        /* renamed from: c, reason: collision with root package name */
        public d f2079c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ w f2080d;

        public c(@NotNull w wVar, @NotNull androidx.lifecycle.k lifecycle, p onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.f2080d = wVar;
            this.f2077a = lifecycle;
            this.f2078b = onBackPressedCallback;
            lifecycle.a(this);
        }

        @Override // androidx.activity.d
        public final void cancel() {
            this.f2077a.c(this);
            p pVar = this.f2078b;
            pVar.getClass();
            Intrinsics.checkNotNullParameter(this, "cancellable");
            pVar.f2055b.remove(this);
            d dVar = this.f2079c;
            if (dVar != null) {
                dVar.cancel();
            }
            this.f2079c = null;
        }

        @Override // androidx.lifecycle.p
        public final void f(@NotNull androidx.lifecycle.r source, @NotNull k.a event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == k.a.ON_START) {
                w wVar = this.f2080d;
                wVar.getClass();
                p onBackPressedCallback = this.f2078b;
                Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
                wVar.f2066c.addLast(onBackPressedCallback);
                d cancellable = new d(wVar, onBackPressedCallback);
                onBackPressedCallback.getClass();
                Intrinsics.checkNotNullParameter(cancellable, "cancellable");
                onBackPressedCallback.f2055b.add(cancellable);
                wVar.d();
                onBackPressedCallback.f2056c = new x(wVar);
                this.f2079c = cancellable;
                return;
            }
            if (event == k.a.ON_STOP) {
                d dVar = this.f2079c;
                if (dVar != null) {
                    dVar.cancel();
                    return;
                }
                return;
            }
            if (event == k.a.ON_DESTROY) {
                cancel();
            }
        }
    }

    /* compiled from: OnBackPressedDispatcher.kt */
    /* loaded from: classes.dex */
    public final class d implements androidx.activity.d {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final p f2081a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ w f2082b;

        public d(@NotNull w wVar, p onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
            this.f2082b = wVar;
            this.f2081a = onBackPressedCallback;
        }

        @Override // androidx.activity.d
        public final void cancel() {
            w wVar = this.f2082b;
            zr.h<p> hVar = wVar.f2066c;
            p pVar = this.f2081a;
            hVar.remove(pVar);
            if (Intrinsics.a(wVar.f2067d, pVar)) {
                pVar.getClass();
                wVar.f2067d = null;
            }
            pVar.getClass();
            Intrinsics.checkNotNullParameter(this, "cancellable");
            pVar.f2055b.remove(this);
            Function0<Unit> function0 = pVar.f2056c;
            if (function0 != null) {
                function0.invoke();
            }
            pVar.f2056c = null;
        }
    }

    /* compiled from: OnBackPressedDispatcher.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class e extends ms.i implements Function0<Unit> {
        public e(w wVar) {
            super(wVar, w.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V");
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            ((w) this.f23697b).d();
            return Unit.f21786a;
        }
    }

    public w(Runnable runnable) {
        OnBackInvokedCallback a10;
        this.f2064a = runnable;
        this.f2065b = null;
        this.f2066c = new zr.h<>();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            if (i10 >= 34) {
                a10 = b.f2072a.a(new q(this), new r(this), new s(this), new t(this));
            } else {
                a10 = a.f2071a.a(new u(this));
            }
            this.f2068e = a10;
        }
    }

    public final void a(@NotNull androidx.lifecycle.r owner, @NotNull p onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        androidx.lifecycle.k lifecycle = owner.getLifecycle();
        if (lifecycle.b() == k.b.DESTROYED) {
            return;
        }
        c cancellable = new c(this, lifecycle, onBackPressedCallback);
        onBackPressedCallback.getClass();
        Intrinsics.checkNotNullParameter(cancellable, "cancellable");
        onBackPressedCallback.f2055b.add(cancellable);
        d();
        onBackPressedCallback.f2056c = new e(this);
    }

    public final void b() {
        p pVar;
        zr.h<p> hVar = this.f2066c;
        ListIterator<p> listIterator = hVar.listIterator(hVar.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                pVar = listIterator.previous();
                if (pVar.f2054a) {
                    break;
                }
            } else {
                pVar = null;
                break;
            }
        }
        p pVar2 = pVar;
        this.f2067d = null;
        if (pVar2 != null) {
            pVar2.a();
            return;
        }
        Runnable runnable = this.f2064a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void c(boolean z10) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f2069f;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f2068e) != null) {
            a aVar = a.f2071a;
            if (z10 && !this.f2070g) {
                aVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                this.f2070g = true;
            } else if (!z10 && this.f2070g) {
                aVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f2070g = false;
            }
        }
    }

    public final void d() {
        boolean z10 = this.h;
        zr.h<p> hVar = this.f2066c;
        boolean z11 = false;
        if (!(hVar instanceof Collection) || !hVar.isEmpty()) {
            Iterator<p> it = hVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().f2054a) {
                    z11 = true;
                    break;
                }
            }
        }
        this.h = z11;
        if (z11 != z10) {
            u0.a<Boolean> aVar = this.f2065b;
            if (aVar != null) {
                aVar.accept(Boolean.valueOf(z11));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                c(z11);
            }
        }
    }

    public w() {
        this(null);
    }
}
