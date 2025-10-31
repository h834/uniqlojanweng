package j1;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataMigrationInitializer.kt */
@es.e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", l = {44, 46}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class f extends es.j implements Function2<Object, cs.a<Object>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public Iterator f17558a;

    /* renamed from: b, reason: collision with root package name */
    public c f17559b;

    /* renamed from: c, reason: collision with root package name */
    public Object f17560c;

    /* renamed from: d, reason: collision with root package name */
    public int f17561d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f17562e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List<c<Object>> f17563f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List<Function1<cs.a<? super Unit>, Object>> f17564i;

    /* compiled from: DataMigrationInitializer.kt */
    @es.e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", f = "DataMigrationInitializer.kt", l = {45}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    public static final class a extends es.j implements Function1<cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f17565a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ c<Object> f17566b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c<Object> cVar, cs.a<? super a> aVar) {
            super(1, aVar);
            this.f17566b = cVar;
        }

        @Override // es.a
        @NotNull
        public final cs.a<Unit> create(@NotNull cs.a<?> aVar) {
            return new a(this.f17566b, aVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(cs.a<? super Unit> aVar) {
            return ((a) create(aVar)).invokeSuspend(Unit.f21786a);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f17565a;
            if (i10 != 0) {
                if (i10 == 1) {
                    yr.i.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                yr.i.b(obj);
                this.f17565a = 1;
                if (this.f17566b.b() == aVar) {
                    return aVar;
                }
            }
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f(List<? extends c<Object>> list, List<Function1<cs.a<? super Unit>, Object>> list2, cs.a<? super f> aVar) {
        super(2, aVar);
        this.f17563f = list;
        this.f17564i = list2;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        f fVar = new f(this.f17563f, this.f17564i, aVar);
        fVar.f17562e = obj;
        return fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, cs.a<Object> aVar) {
        return ((f) create(obj, aVar)).invokeSuspend(Unit.f21786a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0047  */
    @Override // es.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Iterator it;
        List<Function1<cs.a<? super Unit>, Object>> list;
        f fVar;
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f17561d;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    it = this.f17558a;
                    list = (List) this.f17562e;
                    yr.i.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                Object obj2 = this.f17560c;
                c cVar = this.f17559b;
                Iterator it2 = this.f17558a;
                List<Function1<cs.a<? super Unit>, Object>> list2 = (List) this.f17562e;
                yr.i.b(obj);
                f fVar2 = this;
                if (!((Boolean) obj).booleanValue()) {
                    list2.add(new a(cVar, null));
                    fVar2.f17562e = list2;
                    fVar2.f17558a = it2;
                    fVar2.f17559b = null;
                    fVar2.f17560c = null;
                    fVar2.f17561d = 2;
                    obj = cVar.c();
                    if (obj == aVar) {
                        return aVar;
                    }
                    it = it2;
                    list = list2;
                    fVar = fVar2;
                } else {
                    obj = obj2;
                    it = it2;
                    list = list2;
                    fVar = fVar2;
                }
                if (it.hasNext()) {
                    c cVar2 = (c) it.next();
                    fVar.f17562e = list;
                    fVar.f17558a = it;
                    fVar.f17559b = cVar2;
                    fVar.f17560c = obj;
                    fVar.f17561d = 1;
                    Object d5 = cVar2.d();
                    if (d5 == aVar) {
                        return aVar;
                    }
                    Iterator it3 = it;
                    obj2 = obj;
                    obj = d5;
                    fVar2 = fVar;
                    it2 = it3;
                    list2 = list;
                    cVar = cVar2;
                    if (!((Boolean) obj).booleanValue()) {
                    }
                    if (it.hasNext()) {
                        return obj;
                    }
                }
            }
        } else {
            yr.i.b(obj);
            obj = this.f17562e;
            it = this.f17563f.iterator();
            list = this.f17564i;
        }
        fVar = this;
        if (it.hasNext()) {
        }
    }
}
