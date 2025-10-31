package la;

import com.facebook.stetho.server.http.HttpStatus;

/* compiled from: EventStoreConfig.java */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final a f22358a;

    static {
        String str;
        Long l10 = 10485760L;
        Integer valueOf = Integer.valueOf(HttpStatus.HTTP_OK);
        Integer num = 10000;
        Long l11 = 604800000L;
        Integer num2 = 81920;
        if (l10 == null) {
            str = " maxStorageSizeInBytes";
        } else {
            str = "";
        }
        if (valueOf == null) {
            str = str.concat(" loadBatchSize");
        }
        if (num == null) {
            str = a0.f.h(str, " criticalSectionEnterTimeoutMs");
        }
        if (l11 == null) {
            str = a0.f.h(str, " eventCleanUpAge");
        }
        if (num2 == null) {
            str = a0.f.h(str, " maxBlobByteSizePerRow");
        }
        if (str.isEmpty()) {
            f22358a = new a(l10.longValue(), valueOf.intValue(), num.intValue(), l11.longValue(), num2.intValue());
            return;
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public abstract int a();

    public abstract long b();

    public abstract int c();

    public abstract int d();

    public abstract long e();
}
