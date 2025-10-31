package hh;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ms.y;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import ws.g0;

/* compiled from: RemoteSettingsFetcher.kt */
@es.e(c = "com.google.firebase.sessions.settings.RemoteSettingsFetcher$doConfigFetch$2", f = "RemoteSettingsFetcher.kt", l = {68, 70, 73}, m = "invokeSuspend")
/* loaded from: classes2.dex */
public final class e extends es.j implements Function2<g0, cs.a<? super Unit>, Object> {

    /* renamed from: a, reason: collision with root package name */
    public int f15805a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f15806b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map<String, String> f15807c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2<JSONObject, cs.a<? super Unit>, Object> f15808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2<String, cs.a<? super Unit>, Object> f15809e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e(f fVar, Map<String, String> map, Function2<? super JSONObject, ? super cs.a<? super Unit>, ? extends Object> function2, Function2<? super String, ? super cs.a<? super Unit>, ? extends Object> function22, cs.a<? super e> aVar) {
        super(2, aVar);
        this.f15806b = fVar;
        this.f15807c = map;
        this.f15808d = function2;
        this.f15809e = function22;
    }

    @Override // es.a
    @NotNull
    public final cs.a<Unit> create(Object obj, @NotNull cs.a<?> aVar) {
        return new e(this.f15806b, this.f15807c, this.f15808d, this.f15809e, aVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g0 g0Var, cs.a<? super Unit> aVar) {
        return ((e) create(g0Var, aVar)).invokeSuspend(Unit.f21786a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.lang.String] */
    @Override // es.a
    public final Object invokeSuspend(@NotNull Object obj) {
        ds.a aVar = ds.a.COROUTINE_SUSPENDED;
        int i10 = this.f15805a;
        Function2<String, cs.a<? super Unit>, Object> function2 = this.f15809e;
        try {
            if (i10 != 0) {
                if (i10 != 1 && i10 != 2) {
                    if (i10 == 3) {
                        yr.i.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    yr.i.b(obj);
                }
            } else {
                yr.i.b(obj);
                URLConnection openConnection = f.b(this.f15806b).openConnection();
                Intrinsics.d(openConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) openConnection;
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setRequestProperty("Accept", "application/json");
                for (Map.Entry<String, String> entry : this.f15807c.entrySet()) {
                    httpsURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
                int responseCode = httpsURLConnection.getResponseCode();
                if (responseCode == 200) {
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder sb2 = new StringBuilder();
                    y yVar = new y();
                    while (true) {
                        ?? readLine = bufferedReader.readLine();
                        yVar.f23716a = readLine;
                        if (readLine == 0) {
                            break;
                        }
                        sb2.append((String) readLine);
                    }
                    bufferedReader.close();
                    inputStream.close();
                    JSONObject jSONObject = new JSONObject(sb2.toString());
                    Function2<JSONObject, cs.a<? super Unit>, Object> function22 = this.f15808d;
                    this.f15805a = 1;
                    if (function22.invoke(jSONObject, this) == aVar) {
                        return aVar;
                    }
                } else {
                    String str = "Bad response code: " + responseCode;
                    this.f15805a = 2;
                    if (function2.invoke(str, this) == aVar) {
                        return aVar;
                    }
                }
            }
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = e10.toString();
            }
            this.f15805a = 3;
            if (function2.invoke(message, this) == aVar) {
                return aVar;
            }
        }
        return Unit.f21786a;
    }
}
