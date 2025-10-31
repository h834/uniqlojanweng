package l5;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import l5.b;
import ls.n;
import ms.j;
import org.jetbrains.annotations.NotNull;
import yr.i;

/* compiled from: SafeCollector.common.kt */
/* loaded from: classes.dex */
public final class f implements zs.e<l5.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zs.e[] f22184a;

    /* compiled from: Zip.kt */
    /* loaded from: classes.dex */
    public static final class a extends j implements Function0<l5.b[]> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ zs.e[] f22185a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(zs.e[] eVarArr) {
            super(0);
            this.f22185a = eVarArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final l5.b[] invoke() {
            return new l5.b[this.f22185a.length];
        }
    }

    /* compiled from: Zip.kt */
    @es.e(c = "androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1$3", f = "WorkConstraintsTracker.kt", l = {292}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    public static final class b extends es.j implements n<zs.f<? super l5.b>, l5.b[], cs.a<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f22186a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ zs.f f22187b;

        /* renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object[] f22188c;

        public b(cs.a aVar) {
            super(3, aVar);
        }

        @Override // ls.n
        public final Object a(zs.f<? super l5.b> fVar, l5.b[] bVarArr, cs.a<? super Unit> aVar) {
            b bVar = new b(aVar);
            bVar.f22187b = fVar;
            bVar.f22188c = bVarArr;
            return bVar.invokeSuspend(Unit.f21786a);
        }

        @Override // es.a
        public final Object invokeSuspend(@NotNull Object obj) {
            l5.b bVar;
            ds.a aVar = ds.a.COROUTINE_SUSPENDED;
            int i10 = this.f22186a;
            if (i10 != 0) {
                if (i10 == 1) {
                    i.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                i.b(obj);
                zs.f fVar = this.f22187b;
                l5.b[] bVarArr = (l5.b[]) this.f22188c;
                int length = bVarArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        bVar = bVarArr[i11];
                        if (!Intrinsics.a(bVar, b.a.f22176a)) {
                            break;
                        }
                        i11++;
                    } else {
                        bVar = null;
                        break;
                    }
                }
                if (bVar == null) {
                    bVar = b.a.f22176a;
                }
                this.f22186a = 1;
                if (fVar.d(bVar, this) == aVar) {
                    return aVar;
                }
            }
            return Unit.f21786a;
        }
    }

    public f(zs.e[] eVarArr) {
        this.f22184a = eVarArr;
    }

    @Override // zs.e
    public final Object a(@NotNull zs.f<? super l5.b> fVar, @NotNull cs.a frame) {
        zs.e[] eVarArr = this.f22184a;
        at.f fVar2 = new at.f(null, new a(eVarArr), new b(null), fVar, eVarArr);
        at.h hVar = new at.h(frame, frame.getContext());
        Object a10 = ct.a.a(hVar, hVar, fVar2);
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        if (a10 == aVar) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        if (a10 != aVar) {
            a10 = Unit.f21786a;
        }
        if (a10 == aVar) {
            return a10;
        }
        return Unit.f21786a;
    }
}
