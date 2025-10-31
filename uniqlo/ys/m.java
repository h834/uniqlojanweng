package ys;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Produce.kt */
@es.e(c = "kotlinx.coroutines.channels.ProduceKt", f = "Produce.kt", l = {153}, m = "awaitClose")
/* loaded from: classes2.dex */
public final class m extends es.c {

    /* renamed from: a, reason: collision with root package name */
    public q f37807a;

    /* renamed from: b, reason: collision with root package name */
    public Function0 f37808b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f37809c;

    /* renamed from: d, reason: collision with root package name */
    public int f37810d;

    public m(cs.a<? super m> aVar) {
        super(aVar);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f37809c = obj;
        this.f37810d |= Integer.MIN_VALUE;
        return o.a(null, null, this);
    }
}
