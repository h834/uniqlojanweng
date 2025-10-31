package g9;

import androidx.lifecycle.p0;
import com.fastretailing.uqpay.exceptions.NetworkNotAvailableException;
import com.uniqlo.sg.catalogue.R;
import h1.n;
import hr.a0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseViewModel.kt */
/* loaded from: classes.dex */
public abstract class b extends p0 {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final xq.a f14664d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final C0196b f14665e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f14666f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.b<y9.b> f14667i;

    /* compiled from: BaseViewModel.kt */
    /* loaded from: classes.dex */
    public static final class a extends j implements Function1<Boolean, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            b.this.f14665e.s(bool.booleanValue());
            return Unit.f21786a;
        }
    }

    /* compiled from: BaseViewModel.kt */
    /* renamed from: g9.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0196b extends n {

        /* renamed from: c, reason: collision with root package name */
        public int f14669c;

        @Override // h1.n
        public final void s(boolean z10) {
            int i10;
            boolean z11 = true;
            if (!z10 && (i10 = this.f14669c) > 0) {
                this.f14669c = i10 - 1;
            } else if (z10) {
                this.f14669c++;
            }
            if (this.f14669c <= 0) {
                z11 = false;
            }
            super.s(z11);
        }

        public final void u() {
            this.f14669c = 0;
            super.s(false);
        }
    }

    /* compiled from: BaseViewModel.kt */
    /* loaded from: classes.dex */
    public static final class c extends j implements Function0<Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f14670a = 0;

        static {
            new c();
        }

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f21786a;
        }
    }

    public b() {
        xq.a aVar = new xq.a();
        this.f14664d = aVar;
        int i10 = c.f14670a;
        this.f14665e = new C0196b();
        tr.b<Boolean> l10 = androidx.activity.b.l("create(...)");
        this.f14666f = l10;
        this.f14667i = androidx.activity.b.l("create(...)");
        a0 a0Var = new a0(l10);
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        or.a.a(or.c.h(a0Var, null, null, new a(), 3), aVar);
    }

    public static Integer w(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (exception instanceof NetworkNotAvailableException) {
            return Integer.valueOf(R.string.text_no_network_connection);
        }
        return Integer.valueOf(R.string.text_app_error_occuerred);
    }

    @Override // androidx.lifecycle.p0
    public void r() {
        this.f14665e.u();
        this.f14664d.d();
    }

    public final void s(@NotNull y9.b error) {
        Intrinsics.checkNotNullParameter(error, "error");
        vt.a.f33658a.a("emitErrorSignal message = " + error, new Object[0]);
        this.f14667i.c(error);
    }

    public final void t() {
        this.f14666f.c(Boolean.TRUE);
    }

    public final void u() {
        this.f14666f.c(Boolean.FALSE);
    }

    @NotNull
    public final a0 v() {
        tr.b<y9.b> bVar = this.f14667i;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }
}
