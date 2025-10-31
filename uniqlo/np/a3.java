package np;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: StatsTraceContext.java */
/* loaded from: classes2.dex */
public final class a3 {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.f[] f24657a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f24658b = new AtomicBoolean(false);

    static {
        new a3(new androidx.datastore.preferences.protobuf.f[0]);
    }

    public a3(androidx.datastore.preferences.protobuf.f[] fVarArr) {
        this.f24657a = fVarArr;
    }

    public final void a(long j10) {
        for (androidx.datastore.preferences.protobuf.f fVar : this.f24657a) {
            fVar.g(j10);
        }
    }
}
