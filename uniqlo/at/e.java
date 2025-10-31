package at;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import ws.h0;
import ys.q;
import zr.z;

/* compiled from: ChannelFlow.kt */
/* loaded from: classes2.dex */
public abstract class e<T> implements zs.e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f6287a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6288b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final ys.a f6289c;

    public e(@NotNull CoroutineContext coroutineContext, int i10, @NotNull ys.a aVar) {
        this.f6287a = coroutineContext;
        this.f6288b = i10;
        this.f6289c = aVar;
    }

    @Override // zs.e
    public final Object a(@NotNull zs.f<? super T> fVar, @NotNull cs.a<? super Unit> aVar) {
        Object b9 = h0.b(new c(null, fVar, this), aVar);
        if (b9 != ds.a.COROUTINE_SUSPENDED) {
            return Unit.f21786a;
        }
        return b9;
    }

    public abstract Object b(@NotNull q<? super T> qVar, @NotNull cs.a<? super Unit> aVar);

    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        kotlin.coroutines.e eVar = kotlin.coroutines.e.f21798a;
        CoroutineContext coroutineContext = this.f6287a;
        if (coroutineContext != eVar) {
            arrayList.add("context=" + coroutineContext);
        }
        int i10 = this.f6288b;
        if (i10 != -3) {
            arrayList.add("capacity=" + i10);
        }
        ys.a aVar = ys.a.SUSPEND;
        ys.a aVar2 = this.f6289c;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        return androidx.activity.b.h(sb2, z.z(arrayList, ", ", null, null, null, 62), ']');
    }
}
