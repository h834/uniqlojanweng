package mf;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ProtobufEncoder.java */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Map<Class<?>, jf.c<?>> f23189a;

    /* renamed from: b, reason: collision with root package name */
    public final Map<Class<?>, jf.e<?>> f23190b;

    /* renamed from: c, reason: collision with root package name */
    public final jf.c<Object> f23191c;

    /* compiled from: ProtobufEncoder.java */
    /* loaded from: classes2.dex */
    public static final class a implements kf.a<a> {

        /* renamed from: a, reason: collision with root package name */
        public static final lf.a f23192a = new lf.a(1);
    }

    public g(HashMap hashMap, HashMap hashMap2, lf.a aVar) {
        this.f23189a = hashMap;
        this.f23190b = hashMap2;
        this.f23191c = aVar;
    }

    public final void a(@NonNull Object obj, @NonNull ByteArrayOutputStream byteArrayOutputStream) {
        Map<Class<?>, jf.c<?>> map = this.f23189a;
        f fVar = new f(byteArrayOutputStream, map, this.f23190b, this.f23191c);
        if (obj != null) {
            jf.c<?> cVar = map.get(obj.getClass());
            if (cVar != null) {
                cVar.a(obj, fVar);
            } else {
                throw new EncodingException("No encoder for " + obj.getClass());
            }
        }
    }
}
