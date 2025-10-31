package j1;

import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;

/* compiled from: SingleProcessDataStore.kt */
@es.e(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {402, 410}, m = "transformAndWrite")
/* loaded from: classes.dex */
public final class y extends es.c {

    /* renamed from: a, reason: collision with root package name */
    public p f17664a;

    /* renamed from: b, reason: collision with root package name */
    public Object f17665b;

    /* renamed from: c, reason: collision with root package name */
    public Object f17666c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f17667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p<Object> f17668e;

    /* renamed from: f, reason: collision with root package name */
    public int f17669f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(p<Object> pVar, cs.a<? super y> aVar) {
        super(aVar);
        this.f17668e = pVar;
    }

    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f17667d = obj;
        this.f17669f |= Integer.MIN_VALUE;
        LinkedHashSet linkedHashSet = p.f17580k;
        return this.f17668e.j(this, null, null);
    }
}
