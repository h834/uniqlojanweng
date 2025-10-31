package lf;

import android.util.Base64;
import android.util.JsonWriter;
import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.io.Writer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: JsonValueObjectEncoderContext.java */
/* loaded from: classes2.dex */
public final class f implements jf.d, jf.f {

    /* renamed from: a, reason: collision with root package name */
    public boolean f22421a = true;

    /* renamed from: b, reason: collision with root package name */
    public final JsonWriter f22422b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<Class<?>, jf.c<?>> f22423c;

    /* renamed from: d, reason: collision with root package name */
    public final Map<Class<?>, jf.e<?>> f22424d;

    /* renamed from: e, reason: collision with root package name */
    public final jf.c<Object> f22425e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f22426f;

    public f(@NonNull Writer writer, @NonNull HashMap hashMap, @NonNull HashMap hashMap2, a aVar, boolean z10) {
        this.f22422b = new JsonWriter(writer);
        this.f22423c = hashMap;
        this.f22424d = hashMap2;
        this.f22425e = aVar;
        this.f22426f = z10;
    }

    @Override // jf.d
    @NonNull
    public final jf.d a(@NonNull jf.b bVar, boolean z10) {
        String str = bVar.f18016a;
        j();
        JsonWriter jsonWriter = this.f22422b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(z10);
        return this;
    }

    @Override // jf.d
    @NonNull
    public final jf.d b(@NonNull jf.b bVar, long j10) {
        String str = bVar.f18016a;
        j();
        JsonWriter jsonWriter = this.f22422b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(j10);
        return this;
    }

    @Override // jf.d
    @NonNull
    public final jf.d c(@NonNull jf.b bVar, double d5) {
        String str = bVar.f18016a;
        j();
        JsonWriter jsonWriter = this.f22422b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(d5);
        return this;
    }

    @Override // jf.d
    @NonNull
    public final jf.d d(@NonNull jf.b bVar, int i10) {
        String str = bVar.f18016a;
        j();
        JsonWriter jsonWriter = this.f22422b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(i10);
        return this;
    }

    @Override // jf.d
    @NonNull
    public final jf.d e(@NonNull jf.b bVar, Object obj) {
        return i(obj, bVar.f18016a);
    }

    @Override // jf.f
    @NonNull
    public final jf.f f(String str) {
        j();
        this.f22422b.value(str);
        return this;
    }

    @Override // jf.f
    @NonNull
    public final jf.f g(boolean z10) {
        j();
        this.f22422b.value(z10);
        return this;
    }

    @NonNull
    public final f h(Object obj) {
        JsonWriter jsonWriter = this.f22422b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        int i10 = 0;
        if (obj.getClass().isArray()) {
            if (obj instanceof byte[]) {
                j();
                jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
                return this;
            }
            jsonWriter.beginArray();
            if (obj instanceof int[]) {
                int length = ((int[]) obj).length;
                while (i10 < length) {
                    jsonWriter.value(r7[i10]);
                    i10++;
                }
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                int length2 = jArr.length;
                while (i10 < length2) {
                    long j10 = jArr[i10];
                    j();
                    jsonWriter.value(j10);
                    i10++;
                }
            } else if (obj instanceof double[]) {
                double[] dArr = (double[]) obj;
                int length3 = dArr.length;
                while (i10 < length3) {
                    jsonWriter.value(dArr[i10]);
                    i10++;
                }
            } else if (obj instanceof boolean[]) {
                boolean[] zArr = (boolean[]) obj;
                int length4 = zArr.length;
                while (i10 < length4) {
                    jsonWriter.value(zArr[i10]);
                    i10++;
                }
            } else if (obj instanceof Number[]) {
                Number[] numberArr = (Number[]) obj;
                int length5 = numberArr.length;
                while (i10 < length5) {
                    h(numberArr[i10]);
                    i10++;
                }
            } else {
                Object[] objArr = (Object[]) obj;
                int length6 = objArr.length;
                while (i10 < length6) {
                    h(objArr[i10]);
                    i10++;
                }
            }
            jsonWriter.endArray();
            return this;
        }
        if (obj instanceof Collection) {
            jsonWriter.beginArray();
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                h(it.next());
            }
            jsonWriter.endArray();
            return this;
        }
        if (obj instanceof Map) {
            jsonWriter.beginObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                try {
                    i(entry.getValue(), (String) key);
                } catch (ClassCastException e10) {
                    throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e10);
                }
            }
            jsonWriter.endObject();
            return this;
        }
        jf.c<?> cVar = this.f22423c.get(obj.getClass());
        if (cVar != null) {
            jsonWriter.beginObject();
            cVar.a(obj, this);
            jsonWriter.endObject();
            return this;
        }
        jf.e<?> eVar = this.f22424d.get(obj.getClass());
        if (eVar != null) {
            eVar.a(obj, this);
            return this;
        }
        if (obj instanceof Enum) {
            if (obj instanceof g) {
                int number = ((g) obj).getNumber();
                j();
                jsonWriter.value(number);
            } else {
                String name = ((Enum) obj).name();
                j();
                jsonWriter.value(name);
            }
            return this;
        }
        jsonWriter.beginObject();
        this.f22425e.a(obj, this);
        jsonWriter.endObject();
        return this;
    }

    @NonNull
    public final f i(Object obj, @NonNull String str) {
        boolean z10 = this.f22426f;
        JsonWriter jsonWriter = this.f22422b;
        if (z10) {
            if (obj == null) {
                return this;
            }
            j();
            jsonWriter.name(str);
            return h(obj);
        }
        j();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        return h(obj);
    }

    public final void j() {
        if (this.f22421a) {
        } else {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
