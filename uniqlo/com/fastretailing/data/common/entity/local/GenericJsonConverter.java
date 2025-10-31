package com.fastretailing.data.common.entity.local;

import io.objectbox.converter.PropertyConverter;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Type;
import jh.h;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import x7.a;
import yr.d;

/* compiled from: GenericJsonConverter.kt */
@Metadata
/* loaded from: classes.dex */
public class GenericJsonConverter<T> implements PropertyConverter<T, String> {

    @NotNull
    private final h gson;
    private final Class<T> klass;
    private final Type type;

    private GenericJsonConverter(Class<T> cls, Type type) {
        this.klass = cls;
        this.type = type;
        d dVar = a.f35175a;
        this.gson = (h) a.f35175a.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.objectbox.converter.PropertyConverter
    public /* bridge */ /* synthetic */ String convertToDatabaseValue(Object obj) {
        return convertToDatabaseValue((GenericJsonConverter<T>) obj);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public String convertToDatabaseValue(T t7) {
        if (t7 != null) {
            try {
            } catch (IOException unused) {
                return null;
            }
        }
        return this.gson.j(t7);
    }

    @Override // io.objectbox.converter.PropertyConverter
    public T convertToEntityProperty(String str) {
        Object c10;
        if (str == null) {
            return null;
        }
        try {
            Class<T> cls = this.klass;
            if (cls != null) {
                c10 = this.gson.d(cls, str);
            } else {
                Type type = this.type;
                if (type == null) {
                    return null;
                }
                h hVar = this.gson;
                hVar.getClass();
                c10 = hVar.c(new StringReader(str), oh.a.get(type));
            }
            return (T) c10;
        } catch (IOException unused) {
            return null;
        }
    }

    public /* synthetic */ GenericJsonConverter(Class cls, Type type, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : cls, (i10 & 2) != 0 ? null : type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GenericJsonConverter(@NotNull Class<T> klass) {
        this(klass, null);
        Intrinsics.checkNotNullParameter(klass, "klass");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GenericJsonConverter(@NotNull Type type) {
        this(null, type);
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
