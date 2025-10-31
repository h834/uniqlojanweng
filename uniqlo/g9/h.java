package g9;

import android.net.ConnectivityManager;
import com.fastretailing.uqpay.exceptions.NetworkNotAvailableException;
import h9.q;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.r;

/* compiled from: PaymentHelper.kt */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final q f14693a;

    /* renamed from: b, reason: collision with root package name */
    public a f14694b;

    /* renamed from: c, reason: collision with root package name */
    public b f14695c;

    /* renamed from: d, reason: collision with root package name */
    public c f14696d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public String f14697e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public String f14698f;

    /* renamed from: g, reason: collision with root package name */
    public int f14699g;

    /* compiled from: PaymentHelper.kt */
    /* loaded from: classes.dex */
    public interface a {
        void a(@NotNull String str, @NotNull String str2, String str3);

        void b();

        void c(boolean z10, boolean z11);

        void d(@NotNull String str);

        void e();

        void f(@NotNull String str, @NotNull String str2, @NotNull String str3);

        void g(@NotNull String str);
    }

    /* compiled from: PaymentHelper.kt */
    /* loaded from: classes.dex */
    public interface b {
        void a(String str, String str2, String str3, @NotNull Exception exc);
    }

    /* compiled from: PaymentHelper.kt */
    /* loaded from: classes.dex */
    public interface c {
        void M();

        void N(boolean z10);

        void O();
    }

    public h(@NotNull q manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.f14693a = manager;
        this.f14697e = "1234567890123";
        this.f14698f = "";
        this.f14699g = 3;
    }

    public final void a() {
        q qVar = this.f14693a;
        tr.a<Boolean> aVar = qVar.f15708s;
        if (aVar != null) {
            r rVar = qVar.f15701l;
            if (rVar != null) {
                aVar.c(Boolean.valueOf(rVar.c()));
                return;
            } else {
                Intrinsics.k("accountPreferences");
                throw null;
            }
        }
        Intrinsics.k("loginSubject");
        throw null;
    }

    @NotNull
    public final wq.b b() {
        q qVar = this.f14693a;
        ConnectivityManager connectivityManager = qVar.f15703n;
        if (connectivityManager != null) {
            if (!l9.f.b(connectivityManager)) {
                dr.g i10 = wq.b.i(new NetworkNotAvailableException());
                Intrinsics.checkNotNullExpressionValue(i10, "error(...)");
                return i10;
            }
            dr.q f10 = qVar.d(true).c(qVar.H()).f(new c8.q(this, 3));
            Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
            return f10;
        }
        Intrinsics.k("connectivityManager");
        throw null;
    }

    public final void c(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        a aVar = this.f14694b;
        if (aVar != null) {
            aVar.f("UniqloPay", "Click", label);
        }
    }

    public final void d(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        a aVar = this.f14694b;
        if (aVar != null) {
            aVar.f("UniqloPay", "Display", label);
        }
    }

    public final void e(String str, @NotNull Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        b bVar = this.f14695c;
        if (bVar != null) {
            bVar.a(exception.getMessage(), exception.getLocalizedMessage(), str, exception);
        }
    }
}
