package ml;

import an.i1;
import android.util.Base64;
import dr.h;
import gk.o;
import ir.i;
import ir.k;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import wq.o;
import yq.j;

/* compiled from: NativeLoginUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c extends gk.a implements ml.b {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final i8.a<nl.a> f23303g;

    @NotNull
    public final q8.b h;

    /* compiled from: NativeLoginUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T, R> implements j {
        public a() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            nl.a it = (nl.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            c cVar = c.this;
            h A = cVar.h.A();
            String str = it.f24513a;
            q8.b bVar = cVar.h;
            A.c(bVar.i(str)).c(bVar.g(it.f24514b));
            return wq.j.p(it);
        }
    }

    /* compiled from: NativeLoginUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b<T, R> implements j {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f23306b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f23307c;

        public b(String str, String str2) {
            this.f23306b = str;
            this.f23307c = str2;
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            String it = (String) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            i8.a<nl.a> aVar = c.this.f23303g;
            HashMap hashMap = new HashMap(2);
            hashMap.put("loginId", this.f23306b);
            hashMap.put("password", this.f23307c);
            Intrinsics.checkNotNullParameter(hashMap, "<this>");
            String jSONObject = new JSONObject(hashMap).toString();
            Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
            byte[] bytes = jSONObject.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            String encodeToString = Base64.encodeToString(bytes, 0);
            Intrinsics.checkNotNullExpressionValue(encodeToString, "encodeToString(...)");
            return aVar.a(encodeToString, it);
        }
    }

    /* compiled from: NativeLoginUseCaseImpl.kt */
    /* renamed from: ml.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0312c extends ms.j implements Function0<Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f23309b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f23310c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0312c(String str, String str2) {
            super(0);
            this.f23309b = str;
            this.f23310c = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            c.this.O1(this.f23309b, this.f23310c);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull i8.a<nl.a> loginDataManager, @NotNull q8.b accountPreferencesDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(loginDataManager, "loginDataManager");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        this.f23303g = loginDataManager;
        this.h = accountPreferencesDataManager;
    }

    @Override // ml.b
    @NotNull
    public final wq.j<nl.a> K3() {
        wq.j m4 = this.f23303g.b().m(new a());
        Intrinsics.checkNotNullExpressionValue(m4, "flatMap(...)");
        return m4;
    }

    @Override // ml.b
    public final void O1(@NotNull String email, @NotNull String password) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        k f10 = this.h.f();
        b bVar = new b(email, password);
        f10.getClass();
        i iVar = new i(f10, bVar);
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        F5(iVar, o.c.RETRY, new C0312c(email, password));
    }
}
