package a8;

import android.util.Log;
import com.facebook.stetho.common.Utf8Charset;
import io.objectbox.query.PropertyQuery;
import io.objectbox.query.Query;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import jp.cafis.sppay.sdk.api.account.token.CSPAccountOTATokenRequest;
import jp.cafis.sppay.sdk.dto.account.token.CSPAccountOTATokenRequestResultDto;
import jp.cafis.sppay.sdk.factory.CSPApiFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ye.f;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f400a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f401b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f400a = i10;
        this.f401b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean q10;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        bh.c cVar = null;
        switch (this.f400a) {
            case 0:
                i this$0 = (i) this.f401b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String u = this$0.f408c.u();
                Intrinsics.c(u);
                return u;
            case 1:
                String str = (String) this.f401b;
                CSPAccountOTATokenRequest cSPAccountOTATokenRequest = (CSPAccountOTATokenRequest) CSPApiFactory.getApi(CSPAccountOTATokenRequest.class);
                cSPAccountOTATokenRequest.getDto().setAccountMethod(str);
                boolean execute = cSPAccountOTATokenRequest.execute();
                CSPAccountOTATokenRequestResultDto resultDto = cSPAccountOTATokenRequest.getResultDto();
                Intrinsics.checkNotNullExpressionValue(resultDto, "getResultDto(...)");
                return new k9.i(execute, resultDto);
            case 2:
                ff.f fVar = ((ff.e) this.f401b).f13814b;
                ff.j jVar = fVar.f13820f;
                ff.i iVar = fVar.f13816b;
                ff.b bVar = (ff.b) jVar;
                String str2 = bVar.f13801a;
                ye.f.f37512d.getClass();
                String threadName = f.a.a();
                Intrinsics.checkNotNullExpressionValue(threadName, "threadName");
                q10 = kotlin.text.r.q(threadName, "Firebase Blocking Thread #", false);
                if (!Boolean.valueOf(q10).booleanValue()) {
                    String str3 = (String) ye.d.f37510a.invoke();
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                }
                try {
                    HashMap c10 = ff.b.c(iVar);
                    bVar.f13802b.getClass();
                    cf.a aVar = new cf.a(str2, c10);
                    aVar.f7383c.put("User-Agent", "Crashlytics Android SDK/19.2.1");
                    aVar.f7383c.put("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    ff.b.a(aVar, iVar);
                    String str4 = "Requesting settings from " + str2;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str4, null);
                    }
                    String str5 = "Settings query params were: " + c10;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str5, null);
                    }
                    return bVar.d(aVar.b());
                } catch (IOException e10) {
                    Log.e("FirebaseCrashlytics", "Settings request failed.", e10);
                    return null;
                }
            case 3:
                return ((ah.h) this.f401b).c("firebase");
            case 4:
                bh.g gVar = (bh.g) this.f401b;
                synchronized (gVar) {
                    try {
                        fileInputStream = gVar.f6804a.openFileInput(gVar.f6805b);
                        try {
                            int available = fileInputStream.available();
                            byte[] bArr = new byte[available];
                            fileInputStream.read(bArr, 0, available);
                            cVar = bh.c.a(new JSONObject(new String(bArr, Utf8Charset.NAME)));
                            fileInputStream.close();
                        } catch (FileNotFoundException | JSONException unused) {
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return cVar;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream2 = fileInputStream;
                            if (fileInputStream2 != null) {
                                fileInputStream2.close();
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException | JSONException unused2) {
                        fileInputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                return cVar;
            case 5:
                PropertyQuery propertyQuery = (PropertyQuery) this.f401b;
                return propertyQuery.nativeFindStrings(propertyQuery.f17405b, propertyQuery.f17404a.f17407a.c().internalHandle(), propertyQuery.f17406c, false, false, false, null);
            default:
                Query query = (Query) this.f401b;
                Object nativeFindUnique = query.nativeFindUnique(query.f17414p, query.f17407a.c().internalHandle());
                List<wp.a<T, ?>> list = query.f17410d;
                if (list != 0 && nativeFindUnique != null) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        ((wp.a) it.next()).getClass();
                        throw null;
                    }
                }
                return nativeFindUnique;
        }
    }
}
