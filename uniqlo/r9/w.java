package r9;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import g9.h;
import h9.s0;
import java.util.Calendar;
import java.util.Date;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import l9.g;
import org.jetbrains.annotations.NotNull;
import vt.a;

/* compiled from: SMSAuthViewModel.kt */
/* loaded from: classes.dex */
public final class w extends g9.b implements l9.g {

    @NotNull
    public final tr.b<y9.g> A;

    @NotNull
    public final tr.b<y9.g> B;

    @NotNull
    public final tr.b<y9.g> C;
    public boolean D;

    @NotNull
    public final tr.a<Boolean> E;

    @NotNull
    public String F;
    public int G;
    public pe.q H;

    @NotNull
    public final tr.b<y9.g> I;

    @NotNull
    public final tr.b<y9.g> J;

    @NotNull
    public final tr.b<y9.g> K;

    @NotNull
    public final tr.b<y9.g> L;

    @NotNull
    public final tr.b<Pair<r9.a, Exception>> M;

    @NotNull
    public final tr.b<y9.g> N;

    @NotNull
    public final tr.b<Exception> O;

    @NotNull
    public final tr.b<y9.g> P;

    @NotNull
    public final tr.b<y9.g> Q;

    @NotNull
    public final tr.b<y9.g> R;

    @NotNull
    public final tr.b<y9.g> S;

    @NotNull
    public final tr.b<y9.g> T;

    @NotNull
    public final j0 U;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final h9.q f29580p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final g9.h f29581q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final l7.a<x9.b, x9.a> f29582r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f29583s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f29584t;

    @NotNull
    public final h1.o<String> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final h1.n f29585v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final h1.n f29586w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final h1.o<Integer> f29587x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f29588y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final h1.n f29589z;

    /* compiled from: SMSAuthViewModel.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29590a;

        static {
            int[] iArr = new int[o.values().length];
            try {
                iArr[o.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o.BLOCKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f29590a = iArr;
        }
    }

    public w(@NotNull l7.a accountDataManager, @NotNull g9.h paymentHelper, @NotNull h9.q manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(paymentHelper, "paymentHelper");
        Intrinsics.checkNotNullParameter(accountDataManager, "accountDataManager");
        this.f29580p = manager;
        this.f29581q = paymentHelper;
        this.f29582r = accountDataManager;
        this.f29583s = androidx.activity.b.l("create(...)");
        this.f29584t = new h1.o<>("");
        this.u = new h1.o<>("");
        this.f29585v = new h1.n(false);
        this.f29586w = new h1.n(false);
        this.f29587x = new h1.o<>(0);
        this.f29588y = new h1.o<>("");
        this.f29589z = new h1.n(false);
        this.A = androidx.activity.b.l("create(...)");
        this.B = androidx.activity.b.l("create(...)");
        this.C = androidx.activity.b.l("create(...)");
        this.D = true;
        tr.a<Boolean> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.E = D;
        this.F = "";
        this.G = 3;
        this.I = androidx.activity.b.l("create(...)");
        this.J = androidx.activity.b.l("create(...)");
        this.K = androidx.activity.b.l("create(...)");
        this.L = androidx.activity.b.l("create(...)");
        this.M = androidx.activity.b.l("create(...)");
        this.N = androidx.activity.b.l("create(...)");
        this.O = androidx.activity.b.l("create(...)");
        this.P = androidx.activity.b.l("create(...)");
        this.Q = androidx.activity.b.l("create(...)");
        this.R = androidx.activity.b.l("create(...)");
        this.S = androidx.activity.b.l("create(...)");
        this.T = androidx.activity.b.l("create(...)");
        this.U = new j0(this);
    }

    public final void A() {
        boolean z10;
        String receiver = this.u.f15070b;
        if (receiver == null) {
            receiver = "";
        }
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        boolean c10 = new Regex("^0[789]0\\d{8}$").c(receiver);
        h1.n nVar = this.f29586w;
        if (c10 && !this.f29589z.f15069b) {
            z10 = true;
        } else {
            z10 = false;
        }
        nVar.s(z10);
    }

    public final void B() {
        o oVar;
        Calendar currentCalendar = Calendar.getInstance();
        Intrinsics.c(currentCalendar);
        h9.q qVar = this.f29580p;
        qVar.getClass();
        Intrinsics.checkNotNullParameter(currentCalendar, "currentCalendar");
        s0 s0Var = qVar.f15698i;
        if (s0Var != null) {
            if (s0Var.b() > 0) {
                oVar = o.OK;
            } else {
                Calendar calendar = Calendar.getInstance();
                s0 s0Var2 = qVar.f15698i;
                if (s0Var2 != null) {
                    SharedPreferences sharedPreferences = s0Var2.f15730a;
                    if (sharedPreferences != null) {
                        calendar.setTime(new Date(sharedPreferences.getLong("sms_authentication_block_date", 0L)));
                        if (currentCalendar.get(5) == calendar.get(5)) {
                            oVar = o.BLOCKED;
                        } else {
                            s0 s0Var3 = qVar.f15698i;
                            if (s0Var3 != null) {
                                SharedPreferences sharedPreferences2 = s0Var3.f15730a;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().putInt("sms_authentication_remaining_count", 5).apply();
                                    oVar = o.OK;
                                } else {
                                    Intrinsics.k("sharedPreferences");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("local");
                                throw null;
                            }
                        }
                    } else {
                        Intrinsics.k("sharedPreferences");
                        throw null;
                    }
                } else {
                    Intrinsics.k("local");
                    throw null;
                }
            }
            int i10 = a.f29590a[oVar.ordinal()];
            h1.n nVar = this.f29589z;
            if (i10 != 1) {
                if (i10 == 2) {
                    nVar.s(true);
                    A();
                    return;
                }
                return;
            }
            nVar.s(false);
            A();
            return;
        }
        Intrinsics.k("local");
        throw null;
    }

    @Override // l9.g
    public final boolean k(@NotNull String str) {
        return g.a.a(str);
    }

    public final void x() {
        boolean z10;
        if (!this.D) {
            return;
        }
        h.a aVar = this.f29581q.f14694b;
        if (aVar != null) {
            aVar.a("uniqlo_pay", "uniqlo_pay_registration", "send_auth_number");
        }
        final String smsCode = this.f29584t.f15070b;
        final String verificationId = this.f29588y.f15070b;
        boolean z11 = false;
        this.D = false;
        if (smsCode != null && smsCode.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            if (verificationId == null || verificationId.length() == 0) {
                z11 = true;
            }
            if (!z11) {
                final h9.q qVar = this.f29580p;
                qVar.getClass();
                Intrinsics.checkNotNullParameter(verificationId, "verificationId");
                Intrinsics.checkNotNullParameter(smsCode, "smsCode");
                FirebaseAuth.getInstance().a(new pe.o(verificationId, smsCode, null, null, true)).addOnCompleteListener(new OnCompleteListener() { // from class: h9.h
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        q this$0 = q.this;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        String verificationId2 = verificationId;
                        Intrinsics.checkNotNullParameter(verificationId2, "$verificationId");
                        String smsCode2 = smsCode;
                        Intrinsics.checkNotNullParameter(smsCode2, "$smsCode");
                        Intrinsics.checkNotNullParameter(task, "task");
                        if (task.isSuccessful()) {
                            vt.a.f33658a.a("Firebase auth sign in successful", new Object[0]);
                            this$0.N.c(y9.g.f36739a);
                            return;
                        }
                        a.C0488a c0488a = vt.a.f33658a;
                        c0488a.a(a0.a.l("addOnCompleteListener : failed : verificationID : ", verificationId2, ", smsCode : ", smsCode2), new Object[0]);
                        Exception exception = task.getException();
                        c0488a.g("signInWithCredential:failure " + exception, new Object[0]);
                        this$0.Q.c(new Exception(exception));
                        if (exception instanceof FirebaseAuthInvalidCredentialsException) {
                            this$0.P.c(y9.g.f36739a);
                        } else {
                            Intrinsics.c(exception);
                            this$0.O.c(exception);
                        }
                    }
                });
                return;
            }
        }
        this.D = true;
        this.Q.c(y9.g.f36739a);
    }

    public final void y() {
        String str;
        boolean z10;
        y9.g gVar = y9.g.f36739a;
        this.A.c(gVar);
        String str2 = this.u.f15070b;
        if (str2 != null) {
            str = kotlin.text.r.S(str2).toString();
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            this.B.c(gVar);
            return;
        }
        if (!kotlin.text.n.p(str, "+")) {
            str = "+81".concat(str);
        }
        h.a aVar = this.f29581q.f14694b;
        if (aVar != null) {
            aVar.a("uniqlo_pay", "uniqlo_pay_registration", "send_sms");
        }
        this.f29583s.c(str);
    }

    public final void z(pe.q qVar) {
        this.H = qVar;
        h9.q qVar2 = this.f29580p;
        s0 s0Var = qVar2.f15698i;
        if (s0Var != null) {
            int b9 = s0Var.b() - 1;
            if (b9 < 0) {
                b9 = 0;
            }
            s0 s0Var2 = qVar2.f15698i;
            if (s0Var2 != null) {
                SharedPreferences sharedPreferences = s0Var2.f15730a;
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putInt("sms_authentication_remaining_count", b9).apply();
                    long currentTimeMillis = System.currentTimeMillis();
                    s0 s0Var3 = qVar2.f15698i;
                    if (s0Var3 != null) {
                        if (s0Var3.b() <= 0) {
                            s0 s0Var4 = qVar2.f15698i;
                            if (s0Var4 != null) {
                                SharedPreferences sharedPreferences2 = s0Var4.f15730a;
                                if (sharedPreferences2 != null) {
                                    sharedPreferences2.edit().putLong("sms_authentication_block_date", currentTimeMillis).apply();
                                } else {
                                    Intrinsics.k("sharedPreferences");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("local");
                                throw null;
                            }
                        }
                        B();
                        return;
                    }
                    Intrinsics.k("local");
                    throw null;
                }
                Intrinsics.k("sharedPreferences");
                throw null;
            }
            Intrinsics.k("local");
            throw null;
        }
        Intrinsics.k("local");
        throw null;
    }
}
