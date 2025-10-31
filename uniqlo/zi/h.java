package zi;

import android.content.Context;
import android.os.Handler;
import java.io.IOException;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: QueueITApiClient.java */
/* loaded from: classes2.dex */
public final class h implements Callback {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f38435a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f38436b;

    public h(i iVar, Context context) {
        this.f38436b = iVar;
        this.f38435a = new Handler(context.getMainLooper());
    }

    @Override // okhttp3.Callback
    public final void a(RealCall realCall, Response response) {
        i iVar = this.f38436b;
        boolean C = response.C();
        Handler handler = this.f38435a;
        int i10 = 0;
        ResponseBody responseBody = response.f26133i;
        if (!C) {
            handler.post(new e(this, String.format("%s %s", response.f26129c, responseBody.string()), response.f26130d));
            return;
        }
        String string = responseBody.string();
        try {
            JSONObject jSONObject = new JSONObject(string);
            String a10 = i.a(iVar, jSONObject, "QueueId");
            String a11 = i.a(iVar, jSONObject, "QueueUrl");
            if (!jSONObject.isNull("QueueUrlTTLInMinutes")) {
                i10 = jSONObject.optInt("QueueUrlTTLInMinutes", 0);
            }
            handler.post(new f(this, a11, a10, i10, i.a(iVar, jSONObject, "EventTargetUrl"), i.a(iVar, jSONObject, "QueueitToken")));
        } catch (JSONException unused) {
            handler.post(new g(this, string));
        }
    }

    @Override // okhttp3.Callback
    public final void b(RealCall realCall, IOException iOException) {
        this.f38435a.post(new d(this, iOException.toString()));
    }
}
