package es;

import kotlin.jvm.internal.Intrinsics;
import ms.a0;
import ms.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContinuationImpl.kt */
/* loaded from: classes2.dex */
public abstract class j extends c implements ms.g<Object> {
    private final int arity;

    public j(int i10, cs.a<Object> aVar) {
        super(aVar);
        this.arity = i10;
    }

    @Override // ms.g
    public int getArity() {
        return this.arity;
    }

    @Override // es.a
    @NotNull
    public String toString() {
        if (getCompletion() == null) {
            z.f23717a.getClass();
            String a10 = a0.a(this);
            Intrinsics.checkNotNullExpressionValue(a10, "renderLambdaToString(...)");
            return a10;
        }
        return super.toString();
    }

    public j(int i10) {
        this(i10, null);
    }
}
