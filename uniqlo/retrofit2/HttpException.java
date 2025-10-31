package retrofit2;

import java.util.Objects;
import okhttp3.Response;
import rt.z;

/* loaded from: classes2.dex */
public class HttpException extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final int f29670a;

    /* renamed from: b, reason: collision with root package name */
    public final transient z<?> f29671b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HttpException(z<?> zVar) {
        super(r0.toString());
        Objects.requireNonNull(zVar, "response == null");
        StringBuilder sb2 = new StringBuilder("HTTP ");
        Response response = zVar.f30223a;
        sb2.append(response.f26130d);
        sb2.append(" ");
        sb2.append(response.f26129c);
        Response response2 = zVar.f30223a;
        this.f29670a = response2.f26130d;
        String str = response2.f26129c;
        this.f29671b = zVar;
    }
}
