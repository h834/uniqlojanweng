package fb;

import java.lang.ref.WeakReference;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public abstract class u extends s {

    /* renamed from: d, reason: collision with root package name */
    public static final WeakReference f13709d = new WeakReference(null);

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f13710c;

    public u(byte[] bArr) {
        super(bArr);
        this.f13710c = f13709d;
    }

    public abstract byte[] H();

    @Override // fb.s
    public final byte[] c() {
        byte[] bArr;
        synchronized (this) {
            bArr = (byte[]) this.f13710c.get();
            if (bArr == null) {
                bArr = H();
                this.f13710c = new WeakReference(bArr);
            }
        }
        return bArr;
    }
}
