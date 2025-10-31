package zs;

import kotlin.Unit;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import ms.y;
import org.jetbrains.annotations.NotNull;

/* compiled from: Limit.kt */
/* loaded from: classes2.dex */
public final class n implements f<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f39322a;

    public n(y yVar) {
        this.f39322a = yVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zs.f
    public final Object d(Object obj, @NotNull cs.a<? super Unit> aVar) {
        this.f39322a.f23716a = obj;
        throw new AbortFlowException(this);
    }
}
