package hh;

import android.os.Build;
import android.util.Log;
import fh.p;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.time.a;
import ms.y;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import zr.l0;

/* compiled from: RemoteSettings.kt */
/* loaded from: classes2.dex */
public final class d implements j {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f15788a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final gg.c f15789b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final fh.b f15790c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final hh.a f15791d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final yr.d f15792e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final ft.d f15793f;

    /* compiled from: RemoteSettings.kt */
    @es.e(c = "com.google.firebase.sessions.settings.RemoteSettings", f = "RemoteSettings.kt", l = {170, 76, 94}, m = "updateSettings")
    /* loaded from: classes2.dex */
    public static final class a extends es.c {

        /* renamed from: a, reason: collision with root package name */
        public Object f15794a;

        /* renamed from: b, reason: collision with root package name */
        public ft.a f15795b;

        /* renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f15796c;

        /* renamed from: e, reason: collision with root package name */
        public int f15798e;

        public a(cs.a<? super a> aVar) {
            super(aVar);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f15796c = obj;
            this.f15798e |= Integer.MIN_VALUE;
            return d.this.a(this);
        }
    }

    /* compiled from: RemoteSettings.kt */
    @es.e(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", f = "RemoteSettings.kt", l = {125, 128, 131, 133, 134, 136}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class b extends es.j implements Function2<JSONObject, cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public y f15799a;

        /* renamed from: b, reason: collision with root package name */
        public y f15800b;

        /* renamed from: c, reason: collision with root package name */
        public int f15801c;

        /* renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f15802d;

        public b(cs.a<? super b> aVar) {
            super(2, aVar);
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            b bVar = new b(aVar);
            bVar.f15802d = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JSONObject jSONObject, cs.a<? super Unit> aVar) {
            return ((b) create(jSONObject, aVar)).invokeSuspend(Unit.f21786a);
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000f. Please report as an issue. */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:12:0x01bf  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x01c3 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0179  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x014f  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0176  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0125  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00fa  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x00f3  */
        /* JADX WARN: Type inference failed for: r14v13, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Double] */
        @Override // es.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            y yVar;
            y yVar2;
            Boolean bool;
            y yVar3;
            y yVar4;
            y yVar5;
            y yVar6;
            Integer num;
            y yVar7;
            Double d5;
            Integer num2;
            Unit unit;
            Object c10;
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f15801c;
            d dVar = d.this;
            switch (i10) {
                case 0:
                    yr.i.b(obj);
                    JSONObject jSONObject = (JSONObject) this.f15802d;
                    Log.d("SessionConfigFetcher", "Fetched settings: " + jSONObject);
                    y yVar8 = new y();
                    yVar = new y();
                    yVar2 = new y();
                    if (jSONObject.has("app_quality")) {
                        Object obj2 = jSONObject.get("app_quality");
                        Intrinsics.d(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObject2 = (JSONObject) obj2;
                        try {
                            if (jSONObject2.has("sessions_enabled")) {
                                bool = (Boolean) jSONObject2.get("sessions_enabled");
                            } else {
                                bool = null;
                            }
                        } catch (JSONException e10) {
                            e = e10;
                            bool = null;
                        }
                        try {
                            if (jSONObject2.has("sampling_rate")) {
                                yVar8.f23716a = (Double) jSONObject2.get("sampling_rate");
                            }
                            if (jSONObject2.has("session_timeout_seconds")) {
                                yVar.f23716a = (Integer) jSONObject2.get("session_timeout_seconds");
                            }
                            if (jSONObject2.has("cache_duration")) {
                                yVar2.f23716a = (Integer) jSONObject2.get("cache_duration");
                            }
                        } catch (JSONException e11) {
                            e = e11;
                            Log.e("SessionConfigFetcher", "Error parsing the configs remotely fetched: ", e);
                            if (bool == null) {
                            }
                        }
                    } else {
                        bool = null;
                    }
                    if (bool == null) {
                        bool.booleanValue();
                        i e12 = dVar.e();
                        this.f15802d = yVar8;
                        this.f15799a = yVar;
                        this.f15800b = yVar2;
                        this.f15801c = 1;
                        Object c11 = e12.c(i.f15828c, bool, this);
                        if (c11 != ds.a.COROUTINE_SUSPENDED) {
                            c11 = Unit.f21786a;
                        }
                        if (c11 == aVar) {
                            return aVar;
                        }
                        yVar4 = yVar8;
                        yVar5 = yVar;
                        yVar6 = yVar2;
                        yVar2 = yVar6;
                        yVar = yVar5;
                        yVar3 = yVar4;
                        num = (Integer) yVar.f23716a;
                        if (num != null) {
                            num.intValue();
                            i e13 = dVar.e();
                            Integer num3 = (Integer) yVar.f23716a;
                            this.f15802d = yVar3;
                            this.f15799a = yVar2;
                            this.f15800b = null;
                            this.f15801c = 2;
                            Object c12 = e13.c(i.f15830e, num3, this);
                            if (c12 != ds.a.COROUTINE_SUSPENDED) {
                                c12 = Unit.f21786a;
                            }
                            if (c12 == aVar) {
                                return aVar;
                            }
                        }
                        yVar7 = yVar2;
                        d5 = (Double) yVar3.f23716a;
                        if (d5 != null) {
                            d5.doubleValue();
                            i e14 = dVar.e();
                            Double d10 = (Double) yVar3.f23716a;
                            this.f15802d = yVar7;
                            this.f15799a = null;
                            this.f15800b = null;
                            this.f15801c = 3;
                            Object c13 = e14.c(i.f15829d, d10, this);
                            if (c13 != ds.a.COROUTINE_SUSPENDED) {
                                c13 = Unit.f21786a;
                            }
                            if (c13 == aVar) {
                                return aVar;
                            }
                        }
                        num2 = (Integer) yVar7.f23716a;
                        if (num2 != null) {
                            num2.intValue();
                            i e15 = dVar.e();
                            Integer num4 = (Integer) yVar7.f23716a;
                            this.f15802d = null;
                            this.f15799a = null;
                            this.f15800b = null;
                            this.f15801c = 4;
                            Object c14 = e15.c(i.f15831f, num4, this);
                            if (c14 != ds.a.COROUTINE_SUSPENDED) {
                                c14 = Unit.f21786a;
                            }
                            if (c14 == aVar) {
                                return aVar;
                            }
                            unit = Unit.f21786a;
                            if (unit == null) {
                                i e16 = dVar.e();
                                Integer num5 = new Integer(86400);
                                this.f15802d = null;
                                this.f15799a = null;
                                this.f15800b = null;
                                this.f15801c = 5;
                                Object c15 = e16.c(i.f15831f, num5, this);
                                if (c15 != ds.a.COROUTINE_SUSPENDED) {
                                    c15 = Unit.f21786a;
                                }
                                if (c15 == aVar) {
                                    return aVar;
                                }
                            }
                            i e17 = dVar.e();
                            Long l10 = new Long(System.currentTimeMillis());
                            this.f15802d = null;
                            this.f15799a = null;
                            this.f15800b = null;
                            this.f15801c = 6;
                            c10 = e17.c(i.f15832g, l10, this);
                            if (c10 != ds.a.COROUTINE_SUSPENDED) {
                                c10 = Unit.f21786a;
                            }
                            if (c10 == aVar) {
                                return aVar;
                            }
                            return Unit.f21786a;
                        }
                        unit = null;
                        if (unit == null) {
                        }
                        i e172 = dVar.e();
                        Long l102 = new Long(System.currentTimeMillis());
                        this.f15802d = null;
                        this.f15799a = null;
                        this.f15800b = null;
                        this.f15801c = 6;
                        c10 = e172.c(i.f15832g, l102, this);
                        if (c10 != ds.a.COROUTINE_SUSPENDED) {
                        }
                        if (c10 == aVar) {
                        }
                        return Unit.f21786a;
                    }
                    yVar3 = yVar8;
                    num = (Integer) yVar.f23716a;
                    if (num != null) {
                    }
                    yVar7 = yVar2;
                    d5 = (Double) yVar3.f23716a;
                    if (d5 != null) {
                    }
                    num2 = (Integer) yVar7.f23716a;
                    if (num2 != null) {
                    }
                case 1:
                    yVar6 = this.f15800b;
                    yVar5 = this.f15799a;
                    yVar4 = (y) this.f15802d;
                    yr.i.b(obj);
                    yVar2 = yVar6;
                    yVar = yVar5;
                    yVar3 = yVar4;
                    num = (Integer) yVar.f23716a;
                    if (num != null) {
                    }
                    yVar7 = yVar2;
                    d5 = (Double) yVar3.f23716a;
                    if (d5 != null) {
                    }
                    num2 = (Integer) yVar7.f23716a;
                    if (num2 != null) {
                    }
                    break;
                case 2:
                    yVar7 = this.f15799a;
                    yVar3 = (y) this.f15802d;
                    yr.i.b(obj);
                    d5 = (Double) yVar3.f23716a;
                    if (d5 != null) {
                    }
                    num2 = (Integer) yVar7.f23716a;
                    if (num2 != null) {
                    }
                    break;
                case 3:
                    yVar7 = (y) this.f15802d;
                    yr.i.b(obj);
                    num2 = (Integer) yVar7.f23716a;
                    if (num2 != null) {
                    }
                    break;
                case 4:
                    yr.i.b(obj);
                    unit = Unit.f21786a;
                    if (unit == null) {
                    }
                    i e1722 = dVar.e();
                    Long l1022 = new Long(System.currentTimeMillis());
                    this.f15802d = null;
                    this.f15799a = null;
                    this.f15800b = null;
                    this.f15801c = 6;
                    c10 = e1722.c(i.f15832g, l1022, this);
                    if (c10 != ds.a.COROUTINE_SUSPENDED) {
                    }
                    if (c10 == aVar) {
                    }
                    return Unit.f21786a;
                case 5:
                    yr.i.b(obj);
                    i e17222 = dVar.e();
                    Long l10222 = new Long(System.currentTimeMillis());
                    this.f15802d = null;
                    this.f15799a = null;
                    this.f15800b = null;
                    this.f15801c = 6;
                    c10 = e17222.c(i.f15832g, l10222, this);
                    if (c10 != ds.a.COROUTINE_SUSPENDED) {
                    }
                    if (c10 == aVar) {
                    }
                    return Unit.f21786a;
                case 6:
                    yr.i.b(obj);
                    return Unit.f21786a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: RemoteSettings.kt */
    @es.e(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$2", f = "RemoteSettings.kt", l = {}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class c extends es.j implements Function2<String, cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f15804a;

        public c(cs.a<? super c> aVar) {
            super(2, aVar);
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
            c cVar = new c(aVar);
            cVar.f15804a = obj;
            return cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, cs.a<? super Unit> aVar) {
            return ((c) create(str, aVar)).invokeSuspend(Unit.f21786a);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            yr.i.b(obj);
            Log.e("SessionConfigFetcher", "Error failing to fetch the remote configs: " + ((String) this.f15804a));
            return Unit.f21786a;
        }
    }

    public d(@NotNull CoroutineContext backgroundDispatcher, @NotNull gg.c firebaseInstallationsApi, @NotNull fh.b appInfo, @NotNull f configsFetcher, @NotNull j1.h dataStore) {
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(firebaseInstallationsApi, "firebaseInstallationsApi");
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(configsFetcher, "configsFetcher");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.f15788a = backgroundDispatcher;
        this.f15789b = firebaseInstallationsApi;
        this.f15790c = appInfo;
        this.f15791d = configsFetcher;
        this.f15792e = yr.e.a(new hh.c(dataStore));
        this.f15793f = new ft.d(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba A[Catch: all -> 0x016d, TRY_LEAVE, TryCatch #0 {all -> 0x016d, blocks: (B:26:0x0050, B:27:0x00b0, B:29:0x00ba, B:33:0x00c6, B:38:0x0087, B:40:0x0091, B:43:0x009c), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0091 A[Catch: all -> 0x016d, TRY_LEAVE, TryCatch #0 {all -> 0x016d, blocks: (B:26:0x0050, B:27:0x00b0, B:29:0x00ba, B:33:0x00c6, B:38:0x0087, B:40:0x0091, B:43:0x009c), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c A[Catch: all -> 0x016d, TRY_ENTER, TryCatch #0 {all -> 0x016d, blocks: (B:26:0x0050, B:27:0x00b0, B:29:0x00ba, B:33:0x00c6, B:38:0x0087, B:40:0x0091, B:43:0x009c), top: B:7:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    @Override // hh.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull cs.a<? super Unit> aVar) {
        a aVar2;
        ?? r62;
        ft.a aVar3;
        ft.a aVar4;
        d dVar;
        String str;
        try {
            if (aVar instanceof a) {
                aVar2 = (a) aVar;
                int i10 = aVar2.f15798e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar2.f15798e = i10 - Integer.MIN_VALUE;
                    Object obj = aVar2.f15796c;
                    ds.a aVar5 = ds.a.COROUTINE_SUSPENDED;
                    r62 = aVar2.f15798e;
                    if (r62 == 0) {
                        if (r62 != 1) {
                            if (r62 != 2) {
                                if (r62 == 3) {
                                    aVar3 = (ft.a) aVar2.f15794a;
                                    try {
                                        yr.i.b(obj);
                                        Unit unit = Unit.f21786a;
                                        aVar3.b(null);
                                        return Unit.f21786a;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        aVar3.b(null);
                                        throw th;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            aVar4 = aVar2.f15795b;
                            dVar = (d) aVar2.f15794a;
                            yr.i.b(obj);
                            str = ((p) obj).f13938a;
                            if (!Intrinsics.a(str, "")) {
                                Log.w("SessionConfigFetcher", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                Unit unit2 = Unit.f21786a;
                                aVar4.b(null);
                                return unit2;
                            }
                            String format = String.format("%s/%s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2));
                            Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
                            dVar.getClass();
                            String INCREMENTAL = Build.VERSION.INCREMENTAL;
                            Intrinsics.checkNotNullExpressionValue(INCREMENTAL, "INCREMENTAL");
                            String RELEASE = Build.VERSION.RELEASE;
                            Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                            Map f10 = l0.f(new Pair("X-Crashlytics-Installation-ID", str), new Pair("X-Crashlytics-Device-Model", new Regex("/").replace(format, "")), new Pair("X-Crashlytics-OS-Build-Version", new Regex("/").replace(INCREMENTAL, "")), new Pair("X-Crashlytics-OS-Display-Version", new Regex("/").replace(RELEASE, "")), new Pair("X-Crashlytics-API-Client-Version", dVar.f15790c.f13855c));
                            Log.d("SessionConfigFetcher", "Fetching settings from server.");
                            hh.a aVar6 = dVar.f15791d;
                            b bVar = new b(null);
                            c cVar = new c(null);
                            aVar2.f15794a = aVar4;
                            aVar2.f15795b = null;
                            aVar2.f15798e = 3;
                            if (aVar6.a(f10, bVar, cVar, aVar2) == aVar5) {
                                return aVar5;
                            }
                            aVar3 = aVar4;
                            Unit unit3 = Unit.f21786a;
                            aVar3.b(null);
                            return Unit.f21786a;
                        }
                        aVar4 = aVar2.f15795b;
                        dVar = (d) aVar2.f15794a;
                        yr.i.b(obj);
                    } else {
                        yr.i.b(obj);
                        ft.d dVar2 = this.f15793f;
                        if (!dVar2.e() && !e().b()) {
                            return Unit.f21786a;
                        }
                        aVar2.f15794a = this;
                        aVar2.f15795b = dVar2;
                        aVar2.f15798e = 1;
                        if (dVar2.a(aVar2) == aVar5) {
                            return aVar5;
                        }
                        aVar4 = dVar2;
                        dVar = this;
                    }
                    if (dVar.e().b()) {
                        Log.d("SessionConfigFetcher", "Remote settings cache not expired. Using cached values.");
                        Unit unit4 = Unit.f21786a;
                        aVar4.b(null);
                        return unit4;
                    }
                    p.a aVar7 = p.f13937c;
                    gg.c cVar2 = dVar.f15789b;
                    aVar2.f15794a = dVar;
                    aVar2.f15795b = aVar4;
                    aVar2.f15798e = 2;
                    obj = aVar7.a(cVar2, aVar2);
                    if (obj == aVar5) {
                        return aVar5;
                    }
                    str = ((p) obj).f13938a;
                    if (!Intrinsics.a(str, "")) {
                    }
                }
            }
            if (r62 == 0) {
            }
            if (dVar.e().b()) {
            }
        } catch (Throwable th3) {
            th = th3;
            aVar3 = r62;
        }
        aVar2 = new a(aVar);
        Object obj2 = aVar2.f15796c;
        ds.a aVar52 = ds.a.COROUTINE_SUSPENDED;
        r62 = aVar2.f15798e;
    }

    @Override // hh.j
    public final Boolean b() {
        g gVar = e().f15834b;
        if (gVar != null) {
            return gVar.f15813a;
        }
        Intrinsics.k("sessionConfigs");
        throw null;
    }

    @Override // hh.j
    public final kotlin.time.a c() {
        g gVar = e().f15834b;
        if (gVar != null) {
            Integer num = gVar.f15815c;
            if (num == null) {
                return null;
            }
            a.C0281a c0281a = kotlin.time.a.f21848b;
            return new kotlin.time.a(kotlin.time.b.a(num.intValue(), vs.b.SECONDS));
        }
        Intrinsics.k("sessionConfigs");
        throw null;
    }

    @Override // hh.j
    public final Double d() {
        g gVar = e().f15834b;
        if (gVar != null) {
            return gVar.f15814b;
        }
        Intrinsics.k("sessionConfigs");
        throw null;
    }

    public final i e() {
        return (i) this.f15792e.getValue();
    }
}
