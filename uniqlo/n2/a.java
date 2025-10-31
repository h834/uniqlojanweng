package n2;

import android.net.Uri;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: Aes128DataSource.java */
/* loaded from: classes.dex */
public final class a implements androidx.media3.datasource.a {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.media3.datasource.a f23840a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f23841b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f23842c;

    /* renamed from: d, reason: collision with root package name */
    public CipherInputStream f23843d;

    public a(androidx.media3.datasource.a aVar, byte[] bArr, byte[] bArr2) {
        this.f23840a = aVar;
        this.f23841b = bArr;
        this.f23842c = bArr2;
    }

    @Override // androidx.media3.datasource.a
    public final long a(e2.d dVar) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.f23841b, "AES"), new IvParameterSpec(this.f23842c));
                e2.c cVar = new e2.c(this.f23840a, dVar);
                this.f23843d = new CipherInputStream(cVar, cipher);
                cVar.a();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e10) {
                throw new RuntimeException(e10);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // androidx.media3.datasource.a
    public final Map<String, List<String>> b() {
        return this.f23840a.b();
    }

    @Override // androidx.media3.datasource.a
    public final void close() {
        if (this.f23843d != null) {
            this.f23843d = null;
            this.f23840a.close();
        }
    }

    @Override // androidx.media3.datasource.a
    public final Uri getUri() {
        return this.f23840a.getUri();
    }

    @Override // androidx.media3.datasource.a
    public final void m(e2.i iVar) {
        iVar.getClass();
        this.f23840a.m(iVar);
    }

    @Override // a2.h
    public final int read(byte[] bArr, int i10, int i11) {
        this.f23843d.getClass();
        int read = this.f23843d.read(bArr, i10, i11);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
