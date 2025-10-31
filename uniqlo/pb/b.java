package pb;

import ag.x;
import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.r;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.lang.reflect.Field;
import pb.a;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class b<T> extends a.AbstractBinderC0370a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f27366a;

    public b(Object obj) {
        this.f27366a = obj;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public static <T> T c(@NonNull a aVar) {
        if (aVar instanceof b) {
            return (T) ((b) aVar).f27366a;
        }
        IBinder asBinder = aVar.asBinder();
        Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        Field field = null;
        int i10 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i10++;
                field = field2;
            }
        }
        if (i10 == 1) {
            r.j(field);
            if (!field.isAccessible()) {
                field.setAccessible(true);
                try {
                    return (T) field.get(asBinder);
                } catch (IllegalAccessException e10) {
                    throw new IllegalArgumentException("Could not access the field in remoteBinder.", e10);
                } catch (NullPointerException e11) {
                    throw new IllegalArgumentException("Binder object is null.", e11);
                }
            }
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        throw new IllegalArgumentException(x.f("Unexpected number of IObjectWrapper declared fields: ", declaredFields.length));
    }
}
