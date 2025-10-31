package ws;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: Await.kt */
@es.e(c = "kotlinx.coroutines.AwaitKt", f = "Await.kt", l = {66}, m = "joinAll")
/* loaded from: classes2.dex */
public final class e extends es.c {

    /* renamed from: a, reason: collision with root package name */
    public Iterator f34926a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f34927b;

    /* renamed from: c, reason: collision with root package name */
    public int f34928c;

    public e(cs.a<? super e> aVar) {
        super(aVar);
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f34927b = obj;
        this.f34928c |= Integer.MIN_VALUE;
        return d.b(null, this);
    }
}
