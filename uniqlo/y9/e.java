package y9;

import com.facebook.stetho.server.http.HttpStatus;
import com.fastretailing.data.common.ApiException;
import com.fastretailing.data.common.SpaException;
import com.fastretailing.uqpay.exceptions.NetworkNotAvailableException;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;
import vt.a;
import zr.k0;
import zr.l0;

/* compiled from: Failure.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Map<Integer, Function1<String, d>> f36730a = l0.f(new Pair(422, a.f36732a), new Pair(Integer.valueOf(HttpStatus.HTTP_NOT_FOUND), b.f36733a));

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Map<Integer, Function1<Integer, d>> f36731b = k0.b(new Pair(422, c.f36734a));

    /* compiled from: Failure.kt */
    /* loaded from: classes.dex */
    public static final class a extends j implements Function1<String, d> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f36732a = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final d invoke(String str) {
            if (Intrinsics.a(str, "#C-0002-0422")) {
                return d.PAYMENT_REGISTRATION_BLOCKED;
            }
            return null;
        }
    }

    /* compiled from: Failure.kt */
    /* loaded from: classes.dex */
    public static final class b extends j implements Function1<String, d> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f36733a = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final d invoke(String str) {
            if (Intrinsics.a(str, "#C-0000-0404")) {
                return d.PAYMENT_UNLINKED;
            }
            return null;
        }
    }

    /* compiled from: Failure.kt */
    /* loaded from: classes.dex */
    public static final class c extends j implements Function1<Integer, d> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f36734a = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final d invoke(Integer num) {
            boolean z10;
            Integer num2 = num;
            if ((num2 != null && num2.intValue() == 0) || (num2 != null && num2.intValue() == 17057)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return d.COUPON_DISTRIBUTION_MAX_PER_CUSTOMER;
            }
            return d.PAYMENT_REGISTRATION_BLOCKED;
        }
    }

    public static d a(Throwable th2) {
        d invoke;
        d invoke2;
        d defValue = d.DEFAULT;
        Intrinsics.checkNotNullParameter(th2, "<this>");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        if (th2 instanceof ApiException) {
            a.C0488a c0488a = vt.a.f33658a;
            StringBuilder sb2 = new StringBuilder("ApiException code = ");
            ApiException apiException = (ApiException) th2;
            sb2.append(apiException.f7977a);
            sb2.append(", id = ");
            String str = apiException.f7978b;
            sb2.append(str);
            c0488a.a(sb2.toString(), new Object[0]);
            Function1<String, d> function1 = f36730a.get(Integer.valueOf(apiException.f7977a));
            if (function1 == null || (invoke2 = function1.invoke(str)) == null) {
                return d.OTHER_API_ERROR;
            }
            return invoke2;
        }
        if (th2 instanceof SpaException) {
            a.C0488a c0488a2 = vt.a.f33658a;
            StringBuilder sb3 = new StringBuilder("SpaException statusCode = ");
            SpaException spaException = (SpaException) th2;
            sb3.append(spaException.f7982a);
            sb3.append(" code = ");
            Integer num = spaException.f7983b;
            c0488a2.a(a0.a.m(sb3, num, ' '), new Object[0]);
            Function1<Integer, d> function12 = f36731b.get(spaException.f7982a);
            if (function12 != null && (invoke = function12.invoke(num)) != null) {
                return invoke;
            }
            return defValue;
        }
        if (th2 instanceof NetworkNotAvailableException) {
            vt.a.f33658a.a("NetworkNotAvailableException", new Object[0]);
            return d.PAYMENT_NETWORK_NOT_AVAILABLE;
        }
        return defValue;
    }
}
