package l5;

import es.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p5.s;
import ws.g0;
import yr.i;
import zr.q;
import zr.z;
import zs.i;
import zs.r;

/* compiled from: WorkConstraintsTracker.kt */
@es.e(c = "androidx.work.impl.constraints.WorkConstraintsTrackerKt$listen$1", f = "WorkConstraintsTracker.kt", l = {54}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class g extends j implements Function2<g0, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f22189a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f22190b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f22191c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f22192d;

    /* compiled from: WorkConstraintsTracker.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements zs.f {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f22193a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ s f22194b;

        public a(d dVar, s sVar) {
            this.f22193a = dVar;
            this.f22194b = sVar;
        }

        @Override // zs.f
        public final Object d(Object obj, cs.a aVar) {
            this.f22193a.b(this.f22194b, (b) obj);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(e eVar, s sVar, d dVar, cs.a<? super g> aVar) {
        super(2, aVar);
        this.f22190b = eVar;
        this.f22191c = sVar;
        this.f22192d = dVar;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        return new g(this.f22190b, this.f22191c, this.f22192d, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
        return ((g) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a0, code lost:
    
        if (r5.f39281c == r4) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // es.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f22189a;
        if (i10 != 0) {
            if (i10 == 1) {
                i.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            i.b(obj);
            e eVar = this.f22190b;
            eVar.getClass();
            s spec = this.f22191c;
            Intrinsics.checkNotNullParameter(spec, "spec");
            List<m5.d<?>> list = eVar.f22182a;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((m5.d) obj2).b(spec)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(q.i(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m5.d dVar = (m5.d) it.next();
                dVar.getClass();
                arrayList2.add(new zs.b(new m5.c(dVar, null)));
            }
            f fVar = new f((zs.e[]) z.M(arrayList2).toArray(new zs.e[0]));
            i.b bVar = zs.i.f39294a;
            boolean z10 = fVar instanceof r;
            zs.d dVar2 = fVar;
            if (!z10) {
                yr.b bVar2 = zs.i.f39294a;
                i.a aVar2 = zs.i.f39295b;
                if (fVar instanceof zs.d) {
                    zs.d dVar3 = (zs.d) fVar;
                    if (dVar3.f39280b == bVar2) {
                        dVar2 = fVar;
                    }
                }
                dVar2 = new zs.d(fVar);
            }
            a aVar3 = new a(this.f22192d, spec);
            this.f22189a = 1;
            if (dVar2.a(aVar3, this) == aVar) {
                return aVar;
            }
        }
        return Unit.f21786a;
    }
}
