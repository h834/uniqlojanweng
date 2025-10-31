package np;

/* compiled from: ClientStreamListener.java */
/* loaded from: classes2.dex */
public interface t extends c3 {

    /* compiled from: ClientStreamListener.java */
    /* loaded from: classes2.dex */
    public enum a {
        PROCESSED,
        REFUSED,
        DROPPED,
        MISCARRIED
    }

    void b(mp.f0 f0Var);

    void c(mp.l0 l0Var, a aVar, mp.f0 f0Var);
}
