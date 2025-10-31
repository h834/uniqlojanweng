package lq;

/* compiled from: AbstractFlowableWithUpstream.java */
/* loaded from: classes2.dex */
public abstract class a<T, R> extends bq.e<R> {

    /* renamed from: b, reason: collision with root package name */
    public final bq.e<T> f22723b;

    public a(bq.e<T> eVar) {
        if (eVar != null) {
            this.f22723b = eVar;
            return;
        }
        throw new NullPointerException("source is null");
    }
}
