package gl;

import an.a0;
import an.o1;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import n9.i;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: MemberViewModel.kt */
/* loaded from: classes2.dex */
public final class j extends rj.a {

    @NotNull
    public final tr.b<String> A;

    @NotNull
    public final tr.a<o1> B;

    @NotNull
    public final tr.a<Boolean> C;

    @NotNull
    public final h1.o<String> D;

    @NotNull
    public final tr.b<Boolean> E;

    @NotNull
    public final h1.o<String> F;

    @NotNull
    public final h1.o<String> G;

    @NotNull
    public final h1.o<Boolean> H;

    @NotNull
    public final h1.o<String> I;

    @NotNull
    public final h1.o<String> J;

    @NotNull
    public final h1.o<String> K;

    @NotNull
    public final h1.o<Boolean> L;

    @NotNull
    public final h1.o<String> M;

    @NotNull
    public String N;
    public n9.i O;
    public i.b P;

    @NotNull
    public final h1.o<Boolean> Q;

    @NotNull
    public final h1.n R;

    @NotNull
    public final h1.o<Integer> S;
    public boolean T;

    @NotNull
    public final List<c> U;

    @NotNull
    public final List<c> V;
    public boolean W;

    @NotNull
    public List<String> X;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final d f14886p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final il.a f14887q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final nj.h f14888r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final hj.j f14889s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final hj.a f14890t;

    @NotNull
    public final g9.h u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final um.a f14891v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final wq.o f14892w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final wq.o f14893x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final a0 f14894y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final tr.b<c> f14895z;

    /* compiled from: MemberViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14896a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f14897b;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.COUPON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.FUN_CONTENTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.QUESTIONNAIRE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.PURCHASE_HISTORY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.ORDER_HISTORY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c.ORDER_HISTORY_PLST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[c.INFORMATION_SETTING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[c.APP_SETTING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[c.FAQ.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[c.HOW_TO_USE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[c.IQ_CHAT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[c.STORE_LOCATOR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[c.SHOPPING_GUIDE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[c.TERMS_AND_CONDITIONS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[c.PRIVACY_POLICY.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f14896a = iArr;
            int[] iArr2 = new int[i.b.values().length];
            try {
                iArr2[i.b.UNLINKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[i.b.REGISTERED.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            f14897b = iArr2;
        }
    }

    /* compiled from: MemberViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            j.this.x();
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull d useCase, @NotNull il.a membershipUseCase, @NotNull nj.h notificationUseCase, @NotNull hj.j firebaseAnalyticsManager, @NotNull hj.a analyticsManager, @NotNull g9.h paymentHelper, @NotNull um.a storeSelectionUseCase, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler, @NotNull a0 featureFlagsConfiguration) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(membershipUseCase, "membershipUseCase");
        Intrinsics.checkNotNullParameter(notificationUseCase, "notificationUseCase");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(paymentHelper, "paymentHelper");
        Intrinsics.checkNotNullParameter(storeSelectionUseCase, "storeSelectionUseCase");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        this.f14886p = useCase;
        this.f14887q = membershipUseCase;
        this.f14888r = notificationUseCase;
        this.f14889s = firebaseAnalyticsManager;
        this.f14890t = analyticsManager;
        this.u = paymentHelper;
        this.f14891v = storeSelectionUseCase;
        this.f14892w = observeOnScheduler;
        this.f14893x = subscribeOnScheduler;
        this.f14894y = featureFlagsConfiguration;
        this.f14895z = androidx.activity.b.l("create(...)");
        this.A = androidx.activity.b.l("create(...)");
        tr.a<o1> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.B = D;
        tr.a<Boolean> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.C = D2;
        this.D = new h1.o<>("");
        this.E = androidx.activity.b.l("create(...)");
        this.F = new h1.o<>("");
        this.G = new h1.o<>("");
        Boolean bool = Boolean.FALSE;
        this.H = new h1.o<>(bool);
        this.I = new h1.o<>("");
        this.J = new h1.o<>("");
        this.K = new h1.o<>("");
        this.L = new h1.o<>(bool);
        this.M = new h1.o<>("");
        this.N = "";
        this.Q = new h1.o<>(bool);
        this.R = new h1.n(false);
        this.S = new h1.o<>(Integer.valueOf(R.string.text_brighten_display));
        this.U = useCase.R3();
        this.V = useCase.j3();
        this.X = b0.f39229a;
    }

    @Override // rj.a, androidx.lifecycle.p0
    public final void r() {
        this.f29715i.d();
        super.r();
    }

    public final void x() {
        a0 a0Var = this.f14894y;
        boolean b12 = a0Var.b1();
        d dVar = this.f14886p;
        if (b12) {
            dVar.T0();
        }
        if (a0Var.W0()) {
            dVar.N4();
        }
        dVar.k3(new b());
    }

    public final void y(@NotNull c memberMenu) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(memberMenu, "memberMenu");
        int[] iArr = a.f14896a;
        String str3 = null;
        switch (iArr[memberMenu.ordinal()]) {
            case 1:
                str = "Coupon";
                str2 = str;
                break;
            case 2:
                str = "FunContents";
                str2 = str;
                break;
            case 3:
                str = "QuestionnaireForStoreService";
                str2 = str;
                break;
            case 4:
                str = "PurchaseHistory";
                str2 = str;
                break;
            case 5:
            case 6:
                str = "OrderHistory";
                str2 = str;
                break;
            case 7:
                str = "ProfileSettings";
                str2 = str;
                break;
            default:
                str2 = null;
                break;
        }
        if (str2 != null) {
            hj.a.b(this.f14890t, "Membership", "Click", str2, 0L, null, null, null, null, null, null, null, null, null, null, 131064);
        }
        switch (iArr[memberMenu.ordinal()]) {
            case 1:
                str3 = "coupon";
                break;
            case 2:
                str3 = "fun_contents";
                break;
            case 3:
                str3 = "questionnaire_for_store_service";
                break;
            case 4:
                str3 = "purchase_history";
                break;
            case 5:
            case 6:
                str3 = "online_orders";
                break;
            case 7:
                str3 = "profile_settings";
                break;
            case 8:
                str3 = "app_settings";
                break;
            case 9:
                str3 = "contact";
                break;
            case 10:
                str3 = "on_boarding";
                break;
            case 11:
                str3 = "iq_chat_support";
                break;
            case 12:
                str3 = "store_locator";
                break;
            case 13:
                str3 = "shopping_guide";
                break;
            case 14:
                str3 = "terms_conditions";
                break;
            case 15:
                str3 = "privacy_policy";
                break;
        }
        String str4 = str3;
        if (str4 != null) {
            hj.j.t(this.f14889s, "membership", "click_menu", str4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        }
        this.f14895z.c(memberMenu);
    }
}
