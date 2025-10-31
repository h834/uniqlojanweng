package rj;

import androidx.lifecycle.p0;
import ar.a;
import com.fastretailing.data.common.ApiException;
import com.fastretailing.data.common.SpaException;
import com.uniqlo.sg.catalogue.R;
import gk.d0;
import gk.o;
import h1.n;
import hr.a0;
import hr.f0;
import hr.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseViewModel.kt */
/* loaded from: classes2.dex */
public abstract class a extends p0 {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final d0 f29712d;

    /* renamed from: e, reason: collision with root package name */
    public o f29713e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final b f29714f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final xq.a f29715i;

    /* compiled from: BaseViewModel.kt */
    /* renamed from: rj.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0413a extends j implements Function1<Boolean, Unit> {
        public C0413a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            a.this.f29714f.s(bool.booleanValue());
            return Unit.f21786a;
        }
    }

    /* compiled from: BaseViewModel.kt */
    /* loaded from: classes2.dex */
    public final class b extends n {

        /* renamed from: c, reason: collision with root package name */
        public int f29717c;

        @Override // h1.n
        public final void s(boolean z10) {
            int i10;
            boolean z11 = true;
            if (!z10 && (i10 = this.f29717c) > 0) {
                this.f29717c = i10 - 1;
            } else if (z10) {
                this.f29717c++;
            }
            if (this.f29717c <= 0) {
                z11 = false;
            }
            super.s(z11);
        }

        public final void u() {
            this.f29717c = 0;
            super.s(false);
        }
    }

    /* compiled from: BaseViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29718a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f29719b;

        static {
            int[] iArr = new int[o.a.values().length];
            try {
                iArr[o.a.LINKAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o.a.BASKET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o.a.SCAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[o.a.SCAN_QR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[o.a.OFFLINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[o.a.LOCATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[o.a.INVENTORY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[o.a.BACK_IN_STOCK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[o.a.EC_TOKEN_EXPIRED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[o.a.NOTIFICATION_SETTING_UPDATE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[o.a.NOTIFICATION_SETTING_GET.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f29718a = iArr;
            int[] iArr2 = new int[o.c.values().length];
            try {
                iArr2[o.c.LOGOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[o.c.RETRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            f29719b = iArr2;
        }
    }

    public a(@NotNull d0 useCase) {
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        this.f29712d = useCase;
        this.f29714f = new b();
        xq.a aVar = new xq.a();
        this.f29715i = aVar;
        or.a.a(or.c.h(useCase.j4(), null, null, new C0413a(), 3), aVar);
    }

    public static Integer t(o.c cVar) {
        int i10;
        if (cVar == null) {
            i10 = -1;
        } else {
            i10 = c.f29719b[cVar.ordinal()];
        }
        if (i10 != 1) {
            if (i10 != 2) {
                return null;
            }
            return Integer.valueOf(R.string.text_retry);
        }
        return Integer.valueOf(R.string.text_logout);
    }

    @Override // androidx.lifecycle.p0
    public void r() {
        this.f29715i.d();
        this.f29712d.dispose();
        this.f29714f.u();
    }

    @NotNull
    public final f0 s() {
        a0 J4 = this.f29712d.J4();
        rj.b bVar = new rj.b(this);
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        J4.getClass();
        f0 f0Var = new f0(new l(J4, bVar, iVar, hVar), new rj.c(this));
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    public Integer u(@NotNull o failure) {
        int i10;
        Intrinsics.checkNotNullParameter(failure, "failure");
        int i11 = c.f29718a[failure.f14844c.ordinal()];
        int i12 = R.string.text_app_error_occuerred;
        ApiException apiException = null;
        switch (i11) {
            case 1:
                return Integer.valueOf(R.string.text_app_error_failed_get_email);
            case 2:
                return Integer.valueOf(R.string.text_addto_cart_exceed2);
            case 3:
                Throwable th2 = failure.f14842a;
                if (th2 instanceof ApiException) {
                    apiException = (ApiException) th2;
                }
                if (apiException != null) {
                    if (Intrinsics.a(apiException.f7978b, "#C-0000-0404")) {
                        i10 = R.string.text_app_scan_not_found;
                    } else {
                        i10 = R.string.text_scanned_product_unavailable;
                    }
                    i12 = i10;
                }
                return Integer.valueOf(i12);
            case 4:
                return Integer.valueOf(R.string.text_unavailable_qrcode);
            case 5:
                return Integer.valueOf(R.string.text_no_internet_connection);
            case 6:
                return Integer.valueOf(R.string.text_error_failed_get_location);
            case 7:
                return Integer.valueOf(R.string.text_error_failed_get_product_inventory);
            case 8:
                return Integer.valueOf(R.string.text_app_error_general);
            case 9:
                return null;
            case 10:
                return Integer.valueOf(R.string.text_error_notifications_toggle_setting);
            case 11:
                return Integer.valueOf(R.string.text_app_error_general);
            default:
                return Integer.valueOf(R.string.text_app_error_occuerred);
        }
    }

    public final void v() {
        Function0<Unit> function0;
        o oVar = this.f29713e;
        if (oVar != null && (function0 = oVar.f14845d) != null) {
            function0.invoke();
        }
    }

    @NotNull
    public final gk.n w(@NotNull o oVar) {
        boolean z10;
        String str;
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        if (oVar.f14845d != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11 = z10;
        Integer u = u(oVar);
        Throwable th2 = oVar.f14842a;
        if (th2 instanceof ApiException) {
            str = String.valueOf(((ApiException) th2).f7977a);
        } else if (th2 instanceof SpaException) {
            str = String.valueOf(((SpaException) th2).f7982a);
        } else {
            str = null;
        }
        return new gk.n(z11, u, str, t(oVar.f14846e), oVar, oVar.f14843b, 64);
    }
}
