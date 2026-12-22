# Book API

تطبيق بسيط لإدارة الكتب (Spring Boot + Maven) يعيد JSON، لتدريب مبدأ الطبقات وCI وDocker.
البيانات تُخزَّن في قائمة داخل الذاكرة (لا قاعدة بيانات)، وتُفقد عند إعادة التشغيل.

## هيكل الطبقات

```
Controller  ──►  Service (interface)  ──►  Repository (interface)
BookController   BookServiceImpl           InMemoryBookRepository
```

| الطبقة | الصنف | المسؤولية |
|---|---|---|
| العرض | `BookController` | يستقبل طلب HTTP ويمرره للخدمة فقط |
| المنطق | `BookServiceImpl` | قواعد العمل والتحقق (عنوان/مؤلف فارغ، كتاب غير موجود) |
| البيانات | `InMemoryBookRepository` | التخزين في `List` داخل الذاكرة |

- الربط بين الطبقات عبر Interface وبحقن الاعتمادية في الـ constructor.
- الـ Controller لا يصل إلى الـ Repository مباشرة.

## واجهة API

| العملية | الطلب | النتيجة |
|---|---|---|
| عرض كل الكتب | `GET /api/books` | `200` + قائمة JSON |
| إضافة كتاب | `POST /api/books` | `201` + الكتاب، أو `400` إذا كان العنوان/المؤلف فارغًا |
| حذف كتاب | `DELETE /api/books/{id}` | `204`، أو `404` إذا لم يوجد |

حقول الكتاب: `id`, `title`, `author`, `isbn`, `publishedYear`.

## التشغيل باستخدام Docker (المطلوب)

```bash
docker compose up --build
```

يعمل التطبيق على: http://localhost:8080

## التشغيل بدون Docker

المتطلبات: Java 17 وMaven.

```bash
mvn -B package
java -jar target/book-api.jar
```

## تجربة الـ API

```bash
# إضافة كتاب
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"Clean Code","author":"Robert C. Martin","isbn":"9780132350884","publishedYear":2008}'

# عرض كل الكتب
curl http://localhost:8080/api/books

# عنوان فارغ -> 400
curl -i -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"","author":"X"}'

# حذف كتاب
curl -i -X DELETE http://localhost:8080/api/books/1

# حذف كتاب غير موجود -> 404
curl -i -X DELETE http://localhost:8080/api/books/999
```

## CI

الملف `.github/workflows/ci.yml` يعمل عند كل Push وينفذ `mvn -B package`.
