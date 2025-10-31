package zi;

/* compiled from: QueueITEngine.java */
/* loaded from: classes2.dex */
public final class l implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.datastore.preferences.protobuf.f f38445a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38446b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f38447c;

    public l(m mVar, k kVar, String str) {
        this.f38447c = mVar;
        this.f38445a = kVar;
        this.f38446b = str;
    }

    public final void a(a aVar, String str) {
        a aVar2 = a.Queueit_NotAvailable;
        m mVar = this.f38447c;
        if (aVar == aVar2) {
            mVar.f38450c.u();
        } else {
            mVar.f38450c.h(aVar, str);
        }
    }
}
