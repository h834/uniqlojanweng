package s0;

import ag.x;
import android.util.Base64;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: FontRequest.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f30238a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30239b;

    /* renamed from: c, reason: collision with root package name */
    public final String f30240c;

    /* renamed from: d, reason: collision with root package name */
    public final List<List<byte[]>> f30241d;

    /* renamed from: e, reason: collision with root package name */
    public final String f30242e;

    public f(@NonNull String str, @NonNull List list, @NonNull String str2, @NonNull String str3) {
        str.getClass();
        this.f30238a = str;
        str2.getClass();
        this.f30239b = str2;
        this.f30240c = str3;
        list.getClass();
        this.f30241d = list;
        this.f30242e = x.i(str, "-", str2, "-", str3);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f30238a + ", mProviderPackage: " + this.f30239b + ", mQuery: " + this.f30240c + ", mCertificates:");
        int i10 = 0;
        while (true) {
            List<List<byte[]>> list = this.f30241d;
            if (i10 < list.size()) {
                sb2.append(" [");
                List<byte[]> list2 = list.get(i10);
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    sb2.append(" \"");
                    sb2.append(Base64.encodeToString(list2.get(i11), 0));
                    sb2.append("\"");
                }
                sb2.append(" ]");
                i10++;
            } else {
                sb2.append("}mCertificatesArray: 0");
                return sb2.toString();
            }
        }
    }
}
