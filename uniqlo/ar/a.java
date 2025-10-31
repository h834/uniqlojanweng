package ar;

import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import com.fastretailing.data.common.ApiException;
import g9.h;
import h9.q;
import h9.s0;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import q8.r;
import r8.b0;
import rk.i0;
import vt.a;
import wl.e0;

/* compiled from: Functions.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final k f6226a = new k();

    /* renamed from: b, reason: collision with root package name */
    public static final j f6227b = new j();

    /* renamed from: c, reason: collision with root package name */
    public static final h f6228c = new h();

    /* renamed from: d, reason: collision with root package name */
    public static final i f6229d = new i();

    /* renamed from: e, reason: collision with root package name */
    public static final m f6230e = new m();

    /* renamed from: f, reason: collision with root package name */
    public static final n f6231f = new n();

    /* compiled from: Functions.java */
    /* renamed from: ar.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0063a<T1, T2, R> implements yq.j<Object[], R> {

        /* renamed from: a, reason: collision with root package name */
        public final yq.b<? super T1, ? super T2, ? extends R> f6232a;

        public C0063a(yq.b<? super T1, ? super T2, ? extends R> bVar) {
            this.f6232a = bVar;
        }

        @Override // yq.j
        public final Object apply(Object[] objArr) {
            Object[] objArr2 = objArr;
            if (objArr2.length == 2) {
                return this.f6232a.apply(objArr2[0], objArr2[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr2.length);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class b<T1, T2, T3, R> implements yq.j<Object[], R> {

        /* renamed from: a, reason: collision with root package name */
        public final yq.f<T1, T2, T3, R> f6233a;

        public b(yq.f<T1, T2, T3, R> fVar) {
            this.f6233a = fVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // yq.j
        public final Object apply(Object[] objArr) {
            Object[] objArr2 = objArr;
            if (objArr2.length == 3) {
                return this.f6233a.y(objArr2[0], objArr2[1], objArr2[2]);
            }
            throw new IllegalArgumentException("Array of size 3 expected but got " + objArr2.length);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class c<T1, T2, T3, T4, R> implements yq.j<Object[], R> {

        /* renamed from: a, reason: collision with root package name */
        public final yq.g<T1, T2, T3, T4, R> f6234a;

        public c(b0 b0Var) {
            this.f6234a = b0Var;
        }

        @Override // yq.j
        public final Object apply(Object[] objArr) {
            Object[] objArr2 = objArr;
            if (objArr2.length == 4) {
                return this.f6234a.a(objArr2[0], objArr2[1], objArr2[2], objArr2[3]);
            }
            throw new IllegalArgumentException("Array of size 4 expected but got " + objArr2.length);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class d<T1, T2, T3, T4, T5, R> implements yq.j<Object[], R> {

        /* renamed from: a, reason: collision with root package name */
        public final yq.h<T1, T2, T3, T4, T5, R> f6235a;

        public d(e0.o oVar) {
            this.f6235a = oVar;
        }

        @Override // yq.j
        public final Object apply(Object[] objArr) {
            Object[] objArr2 = objArr;
            if (objArr2.length == 5) {
                return this.f6235a.a(objArr2[0], objArr2[1], objArr2[2], objArr2[3], objArr2[4]);
            }
            throw new IllegalArgumentException("Array of size 5 expected but got " + objArr2.length);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class e<T1, T2, T3, T4, T5, T6, T7, R> implements yq.j<Object[], R> {

        /* renamed from: a, reason: collision with root package name */
        public final gl.i f6236a;

        public e(gl.i iVar) {
            this.f6236a = iVar;
        }

        @Override // yq.j
        public final Object apply(Object[] objArr) {
            Boolean bool;
            String analyticsPayStatus;
            boolean z10;
            s9.a aVar;
            boolean z11;
            boolean z12;
            ApiException apiException;
            Integer num;
            s9.a aVar2;
            Object[] objArr2 = objArr;
            if (objArr2.length == 7) {
                boolean z13 = false;
                Object obj = objArr2[0];
                Object obj2 = objArr2[1];
                Object obj3 = objArr2[2];
                Object obj4 = objArr2[3];
                Object obj5 = objArr2[4];
                Object obj6 = objArr2[5];
                Object obj7 = objArr2[6];
                s9.k this$0 = (s9.k) this.f6236a.f14885b;
                n9.a card = (n9.a) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                n9.j payStatus = (n9.j) obj3;
                boolean booleanValue2 = ((Boolean) obj4).booleanValue();
                boolean booleanValue3 = ((Boolean) obj5).booleanValue();
                y9.d failureType = (y9.d) obj6;
                Throwable accountError = (Throwable) obj7;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(card, "card");
                Intrinsics.checkNotNullParameter(payStatus, "payStatus");
                Intrinsics.checkNotNullParameter(failureType, "failureType");
                Intrinsics.checkNotNullParameter(accountError, "accountError");
                a.C0488a c0488a = vt.a.f33658a;
                c0488a.a("===================================================", new Object[0]);
                c0488a.a("PaymentCardViewModel cardViewUpdateStream card = " + card.f24303e, new Object[0]);
                c0488a.a("PaymentCardViewModel cardViewUpdateStream loading = " + booleanValue, new Object[0]);
                c0488a.a("PaymentCardViewModel cardViewUpdateStream payStatus = " + payStatus, new Object[0]);
                c0488a.a("PaymentCardViewModel cardViewUpdateStream smsAuthCompleted = " + booleanValue2, new Object[0]);
                StringBuilder sb2 = new StringBuilder("PaymentCardViewModel cardViewUpdateStream linkageStatus = ");
                h1.n nVar = this$0.E;
                if (nVar != null) {
                    bool = Boolean.valueOf(nVar.f15069b);
                } else {
                    bool = null;
                }
                sb2.append(bool);
                c0488a.a(sb2.toString(), new Object[0]);
                c0488a.a("PaymentCardViewModel cardViewUpdateStream isConnected = " + booleanValue3, new Object[0]);
                c0488a.a("PaymentCardViewModel cardViewUpdateStream failureType = " + failureType, new Object[0]);
                c0488a.a("PaymentCardViewModel cardViewUpdateStream accountError = " + accountError.getMessage(), new Object[0]);
                q qVar = this$0.f30606p;
                r rVar = qVar.f15701l;
                if (rVar != null) {
                    boolean j10 = rVar.j();
                    boolean z14 = qVar.f15693c.f20726b;
                    this$0.f30615z.s(card);
                    this$0.H.c(Boolean.valueOf(j10));
                    if (payStatus.isDeRegistered() && booleanValue2) {
                        this$0.W.c(y9.g.f36739a);
                    }
                    n9.j jVar = n9.j.UNREGISTERED;
                    String str = card.f24302d;
                    if (payStatus == jVar) {
                        analyticsPayStatus = "unregistered";
                    } else {
                        if (payStatus != n9.j.DISABLE) {
                            if (str == null || kotlin.text.n.k(str)) {
                                z13 = true;
                            }
                            if (!z13) {
                                analyticsPayStatus = "enabled";
                            }
                        }
                        analyticsPayStatus = "disabled";
                    }
                    if (!Intrinsics.a(analyticsPayStatus, qVar.l())) {
                        Intrinsics.checkNotNullParameter(analyticsPayStatus, "analyticsPayStatus");
                        s0 s0Var = qVar.f15698i;
                        if (s0Var != null) {
                            Intrinsics.checkNotNullParameter(analyticsPayStatus, "analyticsPayStatus");
                            SharedPreferences sharedPreferences = s0Var.f15730a;
                            if (sharedPreferences != null) {
                                a0.a.r(sharedPreferences, "analytics_payment_stauts", analyticsPayStatus);
                                g9.h hVar = this$0.f30607q;
                                hVar.getClass();
                                Intrinsics.checkNotNullParameter(analyticsPayStatus, "analyticsPayStatus");
                                h.a aVar3 = hVar.f14694b;
                                if (aVar3 != null) {
                                    aVar3.g(analyticsPayStatus);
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
                    String message = accountError.getMessage();
                    if (message != null && message.length() != 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (!z10) {
                        this$0.f30604a0 = true;
                    }
                    Throwable throwable = new w7.a(new jh.h()).a(accountError);
                    y9.d failureType2 = y9.d.DEFAULT;
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    Intrinsics.checkNotNullParameter(failureType2, "failureType");
                    if (booleanValue) {
                        aVar = s9.a.MODE_LOADING;
                    } else if ((payStatus.isBlocked() || failureType == y9.d.PAYMENT_REGISTRATION_BLOCKED) && qVar.p() && booleanValue2) {
                        aVar = s9.a.MODE_PAYMENT_REGISTRATION_BLOCKED;
                    } else if (z14) {
                        if (booleanValue2) {
                            aVar = s9.a.MODE_MAINTENANCE;
                        } else {
                            aVar = s9.a.MODE_PAY_UNREGISTERED_MAINTENANCE;
                        }
                    } else if (booleanValue2 && y9.e.a(throwable) != y9.d.PAYMENT_UNLINKED) {
                        ConnectivityManager connectivityManager = qVar.f15703n;
                        if (connectivityManager != null) {
                            if (l9.f.b(connectivityManager) && y9.e.a(throwable) != y9.d.PAYMENT_NETWORK_NOT_AVAILABLE) {
                                if (payStatus.isDisabled()) {
                                    aVar = s9.a.MODE_PAYMENT_FEATURE_DISABLE;
                                } else {
                                    if (y9.e.a(throwable) == y9.d.OTHER_API_ERROR) {
                                        if (throwable instanceof ApiException) {
                                            apiException = (ApiException) throwable;
                                        } else {
                                            apiException = null;
                                        }
                                        if (apiException != null) {
                                            num = Integer.valueOf(apiException.f7977a);
                                        } else {
                                            num = null;
                                        }
                                        aVar2 = s9.a.MODE_SYSTEM_ERROR;
                                        this$0.f30605b0.s(aVar2);
                                        return new Pair(aVar2, num);
                                    }
                                    if (str != null && str.length() != 0) {
                                        z11 = false;
                                    } else {
                                        z11 = true;
                                    }
                                    if (z11 && payStatus.isEnabled()) {
                                        aVar = s9.a.MODE_PAYMENT_NOT_SET;
                                    } else if (failureType == y9.d.PAYMENT_INFORMATION_MISSING && payStatus.isEnabled()) {
                                        aVar = s9.a.MODE_PAYMENT_ERROR;
                                    } else {
                                        if (card instanceof n9.f) {
                                            z12 = true;
                                            if (((n9.f) card).c(true)) {
                                                aVar = s9.a.MODE_PAYMENT_CARD_EXPIRED;
                                            }
                                        } else {
                                            z12 = true;
                                        }
                                        String str2 = card.f24303e;
                                        if (str2 != null && str2.length() != 0) {
                                            z12 = false;
                                        }
                                        if (!z12) {
                                            aVar = s9.a.MODE_QR;
                                        } else {
                                            aVar = s9.a.MODE_PAYMENT_NOT_SET;
                                        }
                                    }
                                }
                            } else {
                                aVar = s9.a.MODE_PAYMENT_NETWORK_ERROR;
                            }
                        } else {
                            Intrinsics.k("connectivityManager");
                            throw null;
                        }
                    } else {
                        aVar = s9.a.MODE_PAY_UNREGISTERED;
                    }
                    aVar2 = aVar;
                    num = null;
                    this$0.f30605b0.s(aVar2);
                    return new Pair(aVar2, num);
                }
                Intrinsics.k("accountPreferences");
                throw null;
            }
            throw new IllegalArgumentException("Array of size 7 expected but got " + objArr2.length);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class f<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements yq.j<Object[], R> {

        /* renamed from: a, reason: collision with root package name */
        public final yq.i<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> f6237a;

        public f(i0 i0Var) {
            this.f6237a = i0Var;
        }

        @Override // yq.j
        public final Object apply(Object[] objArr) {
            Object[] objArr2 = objArr;
            if (objArr2.length == 9) {
                return this.f6237a.a(objArr2[0], objArr2[1], objArr2[2], objArr2[3], objArr2[4], objArr2[5], objArr2[6], objArr2[7], objArr2[8]);
            }
            throw new IllegalArgumentException("Array of size 9 expected but got " + objArr2.length);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class g<T, U> implements yq.j<T, U> {

        /* renamed from: a, reason: collision with root package name */
        public final Class<U> f6238a = Pair.class;

        @Override // yq.j
        public final U apply(T t7) {
            return this.f6238a.cast(t7);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class l<T, U> implements Callable<U>, yq.l<U>, yq.j<T, U> {

        /* renamed from: a, reason: collision with root package name */
        public final U f6239a;

        public l(U u) {
            this.f6239a = u;
        }

        @Override // yq.j
        public final U apply(T t7) {
            return this.f6239a;
        }

        @Override // java.util.concurrent.Callable
        public final U call() {
            return this.f6239a;
        }

        @Override // yq.l
        public final U get() {
            return this.f6239a;
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class m implements yq.e<Throwable> {
        @Override // yq.e
        public final void accept(Throwable th2) {
            rr.a.a(new OnErrorNotImplementedException(th2));
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class n implements yq.k<Object> {
        @Override // yq.k
        public final boolean test(Object obj) {
            return true;
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class h implements yq.a {
        public final String toString() {
            return "EmptyAction";
        }

        @Override // yq.a
        public final void run() {
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class j implements Runnable {
        public final String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class i implements yq.e<Object> {
        public final String toString() {
            return "EmptyConsumer";
        }

        @Override // yq.e
        public final void accept(Object obj) {
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class k implements yq.j<Object, Object> {
        public final String toString() {
            return "IdentityFunction";
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            return obj;
        }
    }
}
