package j1;

import j1.p;
import org.jetbrains.annotations.NotNull;

/* compiled from: SingleProcessDataStore.kt */
@es.e(c = "androidx.datastore.core.SingleProcessDataStore$readAndInit$api$1", f = "SingleProcessDataStore.kt", l = {503, 337, 339}, m = "updateData")
/* loaded from: classes.dex */
public final class x extends es.c {

    /* renamed from: a, reason: collision with root package name */
    public Object f17656a;

    /* renamed from: b, reason: collision with root package name */
    public Object f17657b;

    /* renamed from: c, reason: collision with root package name */
    public Object f17658c;

    /* renamed from: d, reason: collision with root package name */
    public ms.y f17659d;

    /* renamed from: e, reason: collision with root package name */
    public p f17660e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f17661f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p.d f17662i;

    /* renamed from: p, reason: collision with root package name */
    public int f17663p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(p.d dVar, cs.a<? super x> aVar) {
        super(aVar);
        this.f17662i = dVar;
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f17661f = obj;
        this.f17663p |= Integer.MIN_VALUE;
        return this.f17662i.a(null, this);
    }
}
