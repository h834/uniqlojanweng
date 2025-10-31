package rt;

import okhttp3.Request;

/* compiled from: Call.java */
/* loaded from: classes2.dex */
public interface b<T> extends Cloneable {
    void C(d<T> dVar);

    Request a();

    void cancel();

    /* renamed from: clone */
    b<T> mo7clone();

    z<T> execute();

    boolean h();
}
