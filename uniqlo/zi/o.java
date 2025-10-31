package zi;

/* compiled from: QueueITWaitingRoomProvider.java */
/* loaded from: classes2.dex */
public final class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f38466a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38467b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f38468c;

    public o(n nVar, String str, String str2) {
        this.f38468c = nVar;
        this.f38466a = str;
        this.f38467b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f38468c.a(this.f38466a, this.f38467b);
    }
}
