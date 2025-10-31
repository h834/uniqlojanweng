package zi;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.net.URL;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okhttp3.internal.Util;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: QueueITWaitingRoomProvider.java */
/* loaded from: classes2.dex */
public final class n {

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f38451l = Pattern.compile("\\~rt_(.*?)\\~");

    /* renamed from: a, reason: collision with root package name */
    public final String f38452a;

    /* renamed from: b, reason: collision with root package name */
    public final String f38453b;

    /* renamed from: c, reason: collision with root package name */
    public final String f38454c;

    /* renamed from: d, reason: collision with root package name */
    public final String f38455d;

    /* renamed from: e, reason: collision with root package name */
    public final p f38456e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f38457f;

    /* renamed from: i, reason: collision with root package name */
    public int f38459i;

    /* renamed from: k, reason: collision with root package name */
    public Handler f38461k;
    public int h = 0;

    /* renamed from: j, reason: collision with root package name */
    public b f38460j = new b();

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f38458g = new AtomicBoolean(false);

    /* compiled from: QueueITWaitingRoomProvider.java */
    /* loaded from: classes2.dex */
    public class a implements j {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f38462a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f38463b;

        public a(String str, String str2) {
            this.f38462a = str;
            this.f38463b = str2;
        }

        public final void a(int i10, String str) {
            Log.v("WaitingRoomProvider", String.format("Error: %s: %s", Integer.valueOf(i10), str));
            n nVar = n.this;
            if (i10 >= 400 && i10 < 500) {
                ((l) nVar.f38456e).a(zi.a.INVALID_RESPONSE, String.format("Error %s (%s)", str, Integer.valueOf(i10)));
                nVar.f38458g.set(false);
                return;
            }
            if (nVar.f38459i < 10) {
                new Handler().postDelayed(new o(nVar, this.f38462a, this.f38463b), nVar.f38459i * CloseCodes.NORMAL_CLOSURE);
                nVar.f38459i *= 2;
            } else {
                nVar.f38459i = 1;
                nVar.f38458g.set(false);
                ((l) nVar.f38456e).a(zi.a.Queueit_NotAvailable, "Error! Queue is unavailable.");
            }
        }
    }

    /* compiled from: QueueITWaitingRoomProvider.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10;
            NetworkInfo activeNetworkInfo;
            n nVar = n.this;
            ConnectivityManager connectivityManager = (ConnectivityManager) nVar.f38457f.getSystemService("connectivity");
            if (connectivityManager == null || ((activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected())) {
                z10 = true;
            } else {
                z10 = false;
            }
            AtomicBoolean atomicBoolean = nVar.f38458g;
            if (z10) {
                nVar.a(null, null);
                atomicBoolean.set(false);
                return;
            }
            int i10 = nVar.h + 1;
            nVar.h = i10;
            if (i10 > 5) {
                ((l) nVar.f38456e).a(zi.a.NO_CONNECTION, "No connection");
                atomicBoolean.set(false);
            } else {
                nVar.f38461k.postDelayed(this, 1000L);
            }
        }
    }

    public n(androidx.fragment.app.v vVar, String str, String str2, String str3, l lVar) {
        a7.g.f344b = new WebView(vVar).getSettings().getUserAgentString();
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                this.f38457f = vVar;
                this.f38452a = str;
                this.f38453b = str2;
                this.f38454c = "";
                this.f38455d = str3;
                this.f38456e = lVar;
                this.f38459i = 1;
                return;
            }
            throw new IllegalArgumentException("eventOrAliasId must have a value");
        }
        throw new IllegalArgumentException("customerId must have a value");
    }

    public final void a(String str, String str2) {
        boolean z10;
        Context context = this.f38457f;
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String n10 = a0.a.n(new StringBuilder(), a7.g.f344b, " (sdk: com.queue_it.androidsdk@2.1.7)");
        a aVar = new a(str, str2);
        String str3 = this.f38452a;
        String str4 = this.f38453b;
        i iVar = new i(str3, str4, string, n10, this.f38454c, this.f38455d, str, str2, aVar);
        String format = String.format("%s.queue-it.net", str3);
        String pathSegments = String.format("api/mobileapp/queue/%s/%s/enqueue", str3, str4);
        HttpUrl.Builder builder = new HttpUrl.Builder();
        builder.i("https");
        builder.e(format);
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        int i10 = 0;
        do {
            int f10 = Util.f(pathSegments, i10, pathSegments.length(), "/\\");
            if (f10 < pathSegments.length()) {
                z10 = true;
            } else {
                z10 = false;
            }
            builder.g(i10, f10, pathSegments, z10, false);
            i10 = f10 + 1;
        } while (i10 <= pathSegments.length());
        String str5 = iVar.f38437a;
        builder.b("userId", str5);
        URL url = builder.c().h();
        OkHttpClient okHttpClient = new OkHttpClient();
        String str6 = iVar.f38442f;
        String str7 = iVar.f38441e;
        String str8 = iVar.f38440d;
        String str9 = iVar.f38439c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("userId", str5);
            jSONObject.put("userAgent", iVar.f38438b);
            jSONObject.put("sdkVersion", "Android-2.1.7");
            if (!TextUtils.isEmpty(str9)) {
                jSONObject.put("layoutName", str9);
            }
            if (!TextUtils.isEmpty(str8)) {
                jSONObject.put("language", str8);
            }
            if (!TextUtils.isEmpty(str7)) {
                jSONObject.put("enqueueToken", str7);
            }
            if (!TextUtils.isEmpty(str6)) {
                jSONObject.put("enqueueKey", str6);
            }
            String content = jSONObject.toString();
            RequestBody.f26120a.getClass();
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(content, "<this>");
            Charset charset = Charsets.UTF_8;
            MediaType mediaType = i.h;
            if (mediaType != null) {
                MediaType.Companion companion = MediaType.f26047d;
                Charset a10 = mediaType.a(null);
                if (a10 == null) {
                    MediaType.f26047d.getClass();
                    mediaType = MediaType.Companion.b(mediaType + "; charset=utf-8");
                } else {
                    charset = a10;
                }
            }
            byte[] bytes = content.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            RequestBody$Companion$toRequestBody$2 body = RequestBody.Companion.a(bytes, mediaType, 0, bytes.length);
            StringBuilder sb2 = new StringBuilder("API call ");
            Date time = Calendar.getInstance().getTime();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            sb2.append(simpleDateFormat.format(time));
            sb2.append(": ");
            sb2.append(url.toString());
            sb2.append(": ");
            sb2.append(content);
            Log.v("QueueITApiClient", sb2.toString());
            Request.Builder builder2 = new Request.Builder();
            Intrinsics.checkNotNullParameter(url, "url");
            HttpUrl.Companion companion2 = HttpUrl.f26028k;
            String url2 = url.toString();
            Intrinsics.checkNotNullExpressionValue(url2, "url.toString()");
            companion2.getClass();
            HttpUrl url3 = HttpUrl.Companion.c(url2);
            Intrinsics.checkNotNullParameter(url3, "url");
            builder2.f26115a = url3;
            Intrinsics.checkNotNullParameter(body, "body");
            builder2.e("POST", body);
            FirebasePerfOkHttpClient.enqueue(okHttpClient.b(builder2.b()), new h(iVar, context));
        } catch (JSONException e10) {
            throw new RuntimeException(e10);
        }
    }
}
