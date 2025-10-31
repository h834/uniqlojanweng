package es;

import kotlin.jvm.internal.Intrinsics;
import ms.a0;
import ms.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContinuationImpl.kt */
/* loaded from: classes2.dex */
public abstract class i extends h implements ms.g<Object> {

    /* renamed from: a, reason: collision with root package name */
    public final int f13409a;

    public i(cs.a aVar) {
        super(aVar);
        this.f13409a = 2;
    }

    @Override // ms.g
    public final int getArity() {
        return this.f13409a;
    }

    @Override // es.a
    @NotNull
    public final String toString() {
        if (getCompletion() == null) {
            z.f23717a.getClass();
            String a10 = a0.a(this);
            Intrinsics.checkNotNullExpressionValue(a10, "renderLambdaToString(...)");
            return a10;
        }
        return super.toString();
    }
}
