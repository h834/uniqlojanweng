package ig;

import androidx.annotation.NonNull;
import com.facebook.stetho.common.Utf8Charset;
import fe.f;
import ig.a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PersistedInstallation.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public File f16996a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final f f16997b;

    /* compiled from: PersistedInstallation.java */
    /* loaded from: classes2.dex */
    public enum a {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public c(@NonNull f fVar) {
        this.f16997b = fVar;
    }

    public final File a() {
        if (this.f16996a == null) {
            synchronized (this) {
                if (this.f16996a == null) {
                    f fVar = this.f16997b;
                    fVar.a();
                    this.f16996a = new File(fVar.f13782a.getFilesDir(), "PersistedInstallation." + this.f16997b.f() + ".json");
                }
            }
        }
        return this.f16996a;
    }

    @NonNull
    public final void b(@NonNull ig.a aVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", aVar.f16980b);
            jSONObject.put("Status", aVar.f16981c.ordinal());
            jSONObject.put("AuthToken", aVar.f16982d);
            jSONObject.put("RefreshToken", aVar.f16983e);
            jSONObject.put("TokenCreationEpochInSecs", aVar.f16985g);
            jSONObject.put("ExpiresInSecs", aVar.f16984f);
            jSONObject.put("FisError", aVar.h);
            f fVar = this.f16997b;
            fVar.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", fVar.f13782a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes(Utf8Charset.NAME));
            fileOutputStream.close();
            if (!createTempFile.renameTo(a())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    @NonNull
    public final ig.a c() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(a());
            while (true) {
                try {
                    int read = fileInputStream.read(bArr, 0, 16384);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        a aVar = a.ATTEMPT_MIGRATION;
        int optInt = jSONObject.optInt("Status", aVar.ordinal());
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i10 = d.f16998a;
        a.C0236a c0236a = new a.C0236a();
        c0236a.f16991f = 0L;
        c0236a.b(aVar);
        c0236a.f16990e = 0L;
        c0236a.f16986a = optString;
        c0236a.b(a.values()[optInt]);
        c0236a.f16988c = optString2;
        c0236a.f16989d = optString3;
        c0236a.f16991f = Long.valueOf(optLong);
        c0236a.f16990e = Long.valueOf(optLong2);
        c0236a.f16992g = optString4;
        return c0236a.a();
    }
}
