package fb;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.o0;
import com.google.android.gms.common.internal.p1;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public abstract class s extends p1 {

    /* renamed from: b, reason: collision with root package name */
    public final int f13707b;

    public s(byte[] bArr) {
        boolean z10;
        if (bArr.length == 25) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.android.gms.common.internal.r.b(z10);
        this.f13707b = Arrays.hashCode(bArr);
    }

    public static byte[] b(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    public abstract byte[] c();

    public final boolean equals(Object obj) {
        pb.a zzd;
        if (obj != null && (obj instanceof o0)) {
            try {
                o0 o0Var = (o0) obj;
                if (o0Var.zzc() != this.f13707b || (zzd = o0Var.zzd()) == null) {
                    return false;
                }
                return Arrays.equals(c(), (byte[]) pb.b.c(zzd));
            } catch (RemoteException e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13707b;
    }

    @Override // com.google.android.gms.common.internal.o0
    public final int zzc() {
        return this.f13707b;
    }

    @Override // com.google.android.gms.common.internal.o0
    public final pb.a zzd() {
        return new pb.b(c());
    }
}
