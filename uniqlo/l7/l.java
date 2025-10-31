package l7;

import android.util.Base64OutputStream;
import com.facebook.stetho.common.Utf8Charset;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22285a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22286b;

    public /* synthetic */ l(Object obj, int i10) {
        this.f22285a = i10;
        this.f22286b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String byteArrayOutputStream;
        switch (this.f22285a) {
            case 0:
                st.d it = (st.d) this.f22286b;
                Intrinsics.checkNotNullParameter(it, "$it");
                return it;
            case 1:
                a8.i this$0 = (a8.i) this.f22286b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.f408c.c0();
            case 2:
                r8.t this$02 = (r8.t) this.f22286b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                return this$02.h.a(this$02.f29417t.readTaxonomyTree());
            case 3:
                of.b bVar = (of.b) this.f22286b;
                synchronized (bVar) {
                    of.f fVar = bVar.f25819a.get();
                    ArrayList c10 = fVar.c();
                    fVar.b();
                    JSONArray jSONArray = new JSONArray();
                    for (int i10 = 0; i10 < c10.size(); i10++) {
                        of.g gVar = (of.g) c10.get(i10);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("agent", gVar.b());
                        jSONObject.put("dates", new JSONArray((Collection) gVar.a()));
                        jSONArray.put(jSONObject);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("heartbeats", jSONArray);
                    jSONObject2.put("version", "2");
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
                    try {
                        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                        try {
                            gZIPOutputStream.write(jSONObject2.toString().getBytes(Utf8Charset.NAME));
                            gZIPOutputStream.close();
                            base64OutputStream.close();
                            byteArrayOutputStream = byteArrayOutputStream2.toString(Utf8Charset.NAME);
                        } finally {
                        }
                    } finally {
                    }
                }
                return byteArrayOutputStream;
            default:
                ((TaskCompletionSource) this.f22286b).setResult(null);
                return null;
        }
    }
}
