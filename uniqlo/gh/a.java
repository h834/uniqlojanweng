package gh;

import es.c;
import es.e;
import ft.d;
import gh.b;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.i;
import zr.k0;

/* compiled from: FirebaseSessionsDependencies.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f14785a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final Map<b.a, C0198a> f14786b = Collections.synchronizedMap(new LinkedHashMap());

    /* compiled from: FirebaseSessionsDependencies.kt */
    /* renamed from: gh.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0198a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final ft.a f14787a;

        /* renamed from: b, reason: collision with root package name */
        public gh.b f14788b;

        public C0198a(d mutex) {
            Intrinsics.checkNotNullParameter(mutex, "mutex");
            this.f14787a = mutex;
            this.f14788b = null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0198a)) {
                return false;
            }
            C0198a c0198a = (C0198a) obj;
            if (Intrinsics.a(this.f14787a, c0198a.f14787a) && Intrinsics.a(this.f14788b, c0198a.f14788b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2 = this.f14787a.hashCode() * 31;
            gh.b bVar = this.f14788b;
            if (bVar == null) {
                hashCode = 0;
            } else {
                hashCode = bVar.hashCode();
            }
            return hashCode2 + hashCode;
        }

        @NotNull
        public final String toString() {
            return "Dependency(mutex=" + this.f14787a + ", subscriber=" + this.f14788b + ')';
        }
    }

    /* compiled from: FirebaseSessionsDependencies.kt */
    @e(c = "com.google.firebase.sessions.api.FirebaseSessionsDependencies", f = "FirebaseSessionsDependencies.kt", l = {124}, m = "getRegisteredSubscribers$com_google_firebase_firebase_sessions")
    /* loaded from: classes2.dex */
    public static final class b extends c {

        /* renamed from: a, reason: collision with root package name */
        public Map f14789a;

        /* renamed from: b, reason: collision with root package name */
        public Iterator f14790b;

        /* renamed from: c, reason: collision with root package name */
        public b.a f14791c;

        /* renamed from: d, reason: collision with root package name */
        public ft.a f14792d;

        /* renamed from: e, reason: collision with root package name */
        public Map f14793e;

        /* renamed from: f, reason: collision with root package name */
        public Object f14794f;

        /* renamed from: i, reason: collision with root package name */
        public /* synthetic */ Object f14795i;

        /* renamed from: q, reason: collision with root package name */
        public int f14797q;

        public b(cs.a<? super b> aVar) {
            super(aVar);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14795i = obj;
            this.f14797q |= Integer.MIN_VALUE;
            return a.this.b(this);
        }
    }

    public static C0198a a(b.a aVar) {
        Map<b.a, C0198a> dependencies = f14786b;
        Intrinsics.checkNotNullExpressionValue(dependencies, "dependencies");
        C0198a c0198a = dependencies.get(aVar);
        if (c0198a != null) {
            Intrinsics.checkNotNullExpressionValue(c0198a, "dependencies.getOrElse(s…load time.\"\n      )\n    }");
            return c0198a;
        }
        throw new IllegalStateException("Cannot get dependency " + aVar + ". Dependencies should be added at class load time.");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8 A[Catch: all -> 0x00d1, TRY_ENTER, TryCatch #0 {all -> 0x00d1, blocks: (B:12:0x00a3, B:23:0x00b8, B:24:0x00d0), top: B:11:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00a1 -> B:10:0x00a2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull cs.a<? super Map<b.a, ? extends gh.b>> aVar) {
        b bVar;
        int i10;
        Iterator it;
        Map map;
        if (aVar instanceof b) {
            bVar = (b) aVar;
            int i11 = bVar.f14797q;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bVar.f14797q = i11 - Integer.MIN_VALUE;
                Object obj = bVar.f14795i;
                ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                i10 = bVar.f14797q;
                if (i10 == 0) {
                    if (i10 == 1) {
                        Object key = bVar.f14794f;
                        map = bVar.f14793e;
                        ft.a aVar3 = bVar.f14792d;
                        b.a subscriberName = bVar.f14791c;
                        it = bVar.f14790b;
                        Map map2 = bVar.f14789a;
                        i.b(obj);
                        try {
                            Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
                            gh.b bVar2 = a(subscriberName).f14788b;
                            if (bVar2 == null) {
                                aVar3.b(null);
                                map.put(key, bVar2);
                                map = map2;
                                if (!it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    key = entry.getKey();
                                    subscriberName = (b.a) entry.getKey();
                                    aVar3 = ((C0198a) entry.getValue()).f14787a;
                                    Map map3 = map;
                                    bVar.f14789a = map3;
                                    bVar.f14790b = it;
                                    bVar.f14791c = subscriberName;
                                    bVar.f14792d = aVar3;
                                    bVar.f14793e = map3;
                                    bVar.f14794f = key;
                                    bVar.f14797q = 1;
                                    if (aVar3.a(bVar) == aVar2) {
                                        return aVar2;
                                    }
                                    map2 = map;
                                    Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
                                    gh.b bVar22 = a(subscriberName).f14788b;
                                    if (bVar22 == null) {
                                        throw new IllegalStateException("Subscriber " + subscriberName + " has not been registered.");
                                    }
                                } else {
                                    return map;
                                }
                            }
                        } catch (Throwable th2) {
                            aVar3.b(null);
                            throw th2;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    i.b(obj);
                    Map<b.a, C0198a> dependencies = f14786b;
                    Intrinsics.checkNotNullExpressionValue(dependencies, "dependencies");
                    LinkedHashMap linkedHashMap = new LinkedHashMap(k0.a(dependencies.size()));
                    it = dependencies.entrySet().iterator();
                    map = linkedHashMap;
                    if (!it.hasNext()) {
                    }
                }
            }
        }
        bVar = new b(aVar);
        Object obj2 = bVar.f14795i;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        i10 = bVar.f14797q;
        if (i10 == 0) {
        }
    }
}
