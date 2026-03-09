/****************************************************************************
** Meta object code from reading C++ file 'computerdata.h'
**
** Created by: The Qt Meta Object Compiler version 67 (Qt 5.9.0)
**
** WARNING! All changes made in this file will be lost!
*****************************************************************************/

#include "../../sp200_hight_speed/sp200_hight_speed/computerdata.h"
#include <QtCore/qbytearray.h>
#include <QtCore/qmetatype.h>
#if !defined(Q_MOC_OUTPUT_REVISION)
#error "The header file 'computerdata.h' doesn't include <QObject>."
#elif Q_MOC_OUTPUT_REVISION != 67
#error "This file was generated using the moc from 5.9.0. It"
#error "cannot be used with the include files from this version of Qt."
#error "(The moc has changed too much.)"
#endif

QT_BEGIN_MOC_NAMESPACE
QT_WARNING_PUSH
QT_WARNING_DISABLE_DEPRECATED
struct qt_meta_stringdata_ComputerData_t {
    QByteArrayData data[13];
    char stringdata0[138];
};
#define QT_MOC_LITERAL(idx, ofs, len) \
    Q_STATIC_BYTE_ARRAY_DATA_HEADER_INITIALIZER_WITH_OFFSET(len, \
    qptrdiff(offsetof(qt_meta_stringdata_ComputerData_t, stringdata0) + ofs \
        - idx * sizeof(QByteArrayData)) \
    )
static const qt_meta_stringdata_ComputerData_t qt_meta_stringdata_ComputerData = {
    {
QT_MOC_LITERAL(0, 0, 12), // "ComputerData"
QT_MOC_LITERAL(1, 13, 21), // "sendDataResult_signal"
QT_MOC_LITERAL(2, 35, 0), // ""
QT_MOC_LITERAL(3, 36, 4), // "data"
QT_MOC_LITERAL(4, 41, 4), // "mean"
QT_MOC_LITERAL(5, 46, 3), // "std"
QT_MOC_LITERAL(6, 50, 20), // "showResultMsg_signal"
QT_MOC_LITERAL(7, 71, 7), // "dataStr"
QT_MOC_LITERAL(8, 79, 9), // "numPoints"
QT_MOC_LITERAL(9, 89, 17), // "dealedData_signal"
QT_MOC_LITERAL(10, 107, 9), // "crrentTof"
QT_MOC_LITERAL(11, 117, 11), // "getDataSlot"
QT_MOC_LITERAL(12, 129, 8) // "distance"

    },
    "ComputerData\0sendDataResult_signal\0\0"
    "data\0mean\0std\0showResultMsg_signal\0"
    "dataStr\0numPoints\0dealedData_signal\0"
    "crrentTof\0getDataSlot\0distance"
};
#undef QT_MOC_LITERAL

static const uint qt_meta_data_ComputerData[] = {

 // content:
       7,       // revision
       0,       // classname
       0,    0, // classinfo
       4,   14, // methods
       0,    0, // properties
       0,    0, // enums/sets
       0,    0, // constructors
       0,       // flags
       3,       // signalCount

 // signals: name, argc, parameters, tag, flags
       1,    3,   34,    2, 0x06 /* Public */,
       6,    2,   41,    2, 0x06 /* Public */,
       9,    3,   46,    2, 0x06 /* Public */,

 // slots: name, argc, parameters, tag, flags
      11,    1,   53,    2, 0x0a /* Public */,

 // signals: parameters
    QMetaType::Void, QMetaType::Float, QMetaType::Float, QMetaType::Float,    3,    4,    5,
    QMetaType::Void, QMetaType::QStringList, QMetaType::Int,    7,    8,
    QMetaType::Void, QMetaType::Int, QMetaType::Float, QMetaType::Float,   10,    4,    5,

 // slots: parameters
    QMetaType::Void, QMetaType::Int,   12,

       0        // eod
};

void ComputerData::qt_static_metacall(QObject *_o, QMetaObject::Call _c, int _id, void **_a)
{
    if (_c == QMetaObject::InvokeMetaMethod) {
        ComputerData *_t = static_cast<ComputerData *>(_o);
        Q_UNUSED(_t)
        switch (_id) {
        case 0: _t->sendDataResult_signal((*reinterpret_cast< float(*)>(_a[1])),(*reinterpret_cast< float(*)>(_a[2])),(*reinterpret_cast< float(*)>(_a[3]))); break;
        case 1: _t->showResultMsg_signal((*reinterpret_cast< QStringList(*)>(_a[1])),(*reinterpret_cast< int(*)>(_a[2]))); break;
        case 2: _t->dealedData_signal((*reinterpret_cast< int(*)>(_a[1])),(*reinterpret_cast< float(*)>(_a[2])),(*reinterpret_cast< float(*)>(_a[3]))); break;
        case 3: _t->getDataSlot((*reinterpret_cast< int(*)>(_a[1]))); break;
        default: ;
        }
    } else if (_c == QMetaObject::IndexOfMethod) {
        int *result = reinterpret_cast<int *>(_a[0]);
        void **func = reinterpret_cast<void **>(_a[1]);
        {
            typedef void (ComputerData::*_t)(float , float , float );
            if (*reinterpret_cast<_t *>(func) == static_cast<_t>(&ComputerData::sendDataResult_signal)) {
                *result = 0;
                return;
            }
        }
        {
            typedef void (ComputerData::*_t)(QStringList , int );
            if (*reinterpret_cast<_t *>(func) == static_cast<_t>(&ComputerData::showResultMsg_signal)) {
                *result = 1;
                return;
            }
        }
        {
            typedef void (ComputerData::*_t)(int , float , float );
            if (*reinterpret_cast<_t *>(func) == static_cast<_t>(&ComputerData::dealedData_signal)) {
                *result = 2;
                return;
            }
        }
    }
}

const QMetaObject ComputerData::staticMetaObject = {
    { &QObject::staticMetaObject, qt_meta_stringdata_ComputerData.data,
      qt_meta_data_ComputerData,  qt_static_metacall, nullptr, nullptr}
};


const QMetaObject *ComputerData::metaObject() const
{
    return QObject::d_ptr->metaObject ? QObject::d_ptr->dynamicMetaObject() : &staticMetaObject;
}

void *ComputerData::qt_metacast(const char *_clname)
{
    if (!_clname) return nullptr;
    if (!strcmp(_clname, qt_meta_stringdata_ComputerData.stringdata0))
        return static_cast<void*>(const_cast< ComputerData*>(this));
    return QObject::qt_metacast(_clname);
}

int ComputerData::qt_metacall(QMetaObject::Call _c, int _id, void **_a)
{
    _id = QObject::qt_metacall(_c, _id, _a);
    if (_id < 0)
        return _id;
    if (_c == QMetaObject::InvokeMetaMethod) {
        if (_id < 4)
            qt_static_metacall(this, _c, _id, _a);
        _id -= 4;
    } else if (_c == QMetaObject::RegisterMethodArgumentMetaType) {
        if (_id < 4)
            *reinterpret_cast<int*>(_a[0]) = -1;
        _id -= 4;
    }
    return _id;
}

// SIGNAL 0
void ComputerData::sendDataResult_signal(float _t1, float _t2, float _t3)
{
    void *_a[] = { nullptr, const_cast<void*>(reinterpret_cast<const void*>(&_t1)), const_cast<void*>(reinterpret_cast<const void*>(&_t2)), const_cast<void*>(reinterpret_cast<const void*>(&_t3)) };
    QMetaObject::activate(this, &staticMetaObject, 0, _a);
}

// SIGNAL 1
void ComputerData::showResultMsg_signal(QStringList _t1, int _t2)
{
    void *_a[] = { nullptr, const_cast<void*>(reinterpret_cast<const void*>(&_t1)), const_cast<void*>(reinterpret_cast<const void*>(&_t2)) };
    QMetaObject::activate(this, &staticMetaObject, 1, _a);
}

// SIGNAL 2
void ComputerData::dealedData_signal(int _t1, float _t2, float _t3)
{
    void *_a[] = { nullptr, const_cast<void*>(reinterpret_cast<const void*>(&_t1)), const_cast<void*>(reinterpret_cast<const void*>(&_t2)), const_cast<void*>(reinterpret_cast<const void*>(&_t3)) };
    QMetaObject::activate(this, &staticMetaObject, 2, _a);
}
QT_WARNING_POP
QT_END_MOC_NAMESPACE
