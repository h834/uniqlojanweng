package zs;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: Share.kt */
/* loaded from: classes2.dex */
public final class w<T> implements f<T> {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r1v1, types: [int, at.k] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Unit a(@NotNull cs.a aVar) {
        v vVar;
        ?? r1;
        try {
            if (aVar instanceof v) {
                vVar = (v) aVar;
                int i10 = vVar.f39345e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    vVar.f39345e = i10 - Integer.MIN_VALUE;
                    Object obj = vVar.f39343c;
                    ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
                    r1 = vVar.f39345e;
                    if (r1 == 0) {
                        if (r1 != 1) {
                            if (r1 == 2) {
                                yr.i.b(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            at.k kVar = vVar.f39342b;
                            w wVar = vVar.f39341a;
                            yr.i.b(obj);
                            kVar.releaseIntercepted();
                            wVar.getClass();
                        }
                        return Unit.f21786a;
                    }
                    yr.i.b(obj);
                    at.k kVar2 = new at.k(null, vVar.getContext());
                    vVar.f39341a = this;
                    vVar.f39342b = kVar2;
                    vVar.f39345e = 1;
                    throw null;
                }
            }
            if (r1 == 0) {
            }
        } catch (Throwable th2) {
            r1.releaseIntercepted();
            throw th2;
        }
        vVar = new v(this, aVar);
        Object obj2 = vVar.f39343c;
        ds.a aVar22 = ds.a.COROUTINE_SUSPENDED;
        r1 = vVar.f39345e;
    }

    @Override // zs.f
    public final Object d(T t7, @NotNull cs.a<? super Unit> aVar) {
        throw null;
    }
}
