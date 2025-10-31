package tg;

/* compiled from: FirebasePerfApplicationInfoValidator.java */
/* loaded from: classes2.dex */
public final class a extends e {

    /* renamed from: b, reason: collision with root package name */
    public static final rg.a f31691b = rg.a.d();

    /* renamed from: a, reason: collision with root package name */
    public final yg.c f31692a;

    public a(yg.c cVar) {
        this.f31692a = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0062 A[RETURN] */
    @Override // tg.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        boolean z10;
        rg.a aVar = f31691b;
        yg.c cVar = this.f31692a;
        if (cVar == null) {
            aVar.f("ApplicationInfo is null");
        } else if (!cVar.Q()) {
            aVar.f("GoogleAppId is null");
        } else if (!cVar.O()) {
            aVar.f("AppInstanceId is null");
        } else if (!cVar.P()) {
            aVar.f("ApplicationProcessState is null");
        } else {
            if (cVar.N()) {
                if (!cVar.L().K()) {
                    aVar.f("AndroidAppInfo.packageName is null");
                } else if (!cVar.L().L()) {
                    aVar.f("AndroidAppInfo.sdkVersion is null");
                }
            }
            z10 = true;
            if (!z10) {
                return true;
            }
            aVar.f("ApplicationInfo is invalid");
            return false;
        }
        z10 = false;
        if (!z10) {
        }
    }
}
