package j1;

import org.jetbrains.annotations.NotNull;

/* compiled from: SingleProcessDataStore.kt */
@es.e(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {276, 281, 284}, m = "handleUpdate")
/* loaded from: classes.dex */
public final class w extends es.c {

    /* renamed from: a, reason: collision with root package name */
    public Object f17650a;

    /* renamed from: b, reason: collision with root package name */
    public p f17651b;

    /* renamed from: c, reason: collision with root package name */
    public ws.t f17652c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f17653d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p<Object> f17654e;

    /* renamed from: f, reason: collision with root package name */
    public int f17655f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(p<Object> pVar, cs.a<? super w> aVar) {
        super(aVar);
        this.f17654e = pVar;
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f17653d = obj;
        this.f17655f |= Integer.MIN_VALUE;
        return p.c(this.f17654e, null, this);
    }
}
